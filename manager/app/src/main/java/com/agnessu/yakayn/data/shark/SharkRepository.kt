package com.agnessu.yakayn.data.shark

import android.content.Context
import android.os.Build
import android.system.Os
import com.agnessu.yakayn.R
import com.agnessu.yakayn.data.shizuku.ShizukuExploitRunner
import com.agnessu.yakayn.data.shizuku.ShizukuStatus
import java.io.File
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Which Shark-en kernel chain (and therefore which prebuilt runner) matches
 * the device. The label is shown on the Shark page; runner/args/kmi are the
 * contract the vendored runners expect (see shark/README.md).
 */
enum class SharkChain(
    val label: String,
    val runner: String,
    val args: List<String>,
    val kmi: String?,
    val needsPayloadCmd: Boolean = false,
) {
    CVE61821("CVE-2026-98260 · 6.18.21", "libk61821.so", listOf("run"), "android17-6.18"),
    CVE61821_P("CVE-2026-98260 · 6.18.21 (OnePlus 16 P)", "libk61821p.so", listOf("run"), "android17-6.18"),
    CVE61821_P553("CVE-2026-98260 · 6.18.21 (OnePlus 16 P553)", "libk61821p553.so", listOf("run"), "android17-6.18"),
    CVE61821_G805("CVE-2026-98260 · 6.18.21 (G805)", "libk61821g805.so", listOf("run"), "android17-6.18"),
    CVE61821_G805B("CVE-2026-98260 · 6.18.21 (G805B)", "libk61821g805b.so", listOf("run"), "android17-6.18"),
    CVE61269("CVE-2026-98260 · 6.12.69", "libk61269.so", listOf("run"), "android16-6.12"),
    CVE61269_NOTE15("CVE-2026-98260 · 6.12.69 (Note 15)", "libk61269.so", listOf("run"), "android16-6.12"),
    CVE61238("CVE-2026-98260 · 6.12.38", "libk61238.so", listOf("run"), "android16-6.12"),
    CVE61258("CVE-2026-98260 · 6.12.58", "libk61258.so", listOf("run"), "android16-6.12"),
    CVE66118("CVE-2026-98260 · 6.6.118", "libk66118.so", listOf("run"), "android15-6.6"),
    CVE66118_X8PROMAX("CVE-2026-98260 · 6.6.118 (X8 Pro Max)", "libk66118.so", listOf("run"), "android15-6.6"),
    CVE66118_X7PRO("CVE-2026-98260 · 6.6.118 (X7 Pro)", "libk66118.so", listOf("run"), "android15-6.6"),
    CVE66118_F7("CVE-2026-98260 · 6.6.118 (F7)", "libk66118.so", listOf("run"), "android15-6.6"),
    CVE66118_PADMINI("CVE-2026-98260 · 6.6.118 (Pad Mini)", "libk66118.so", listOf("run"), "android15-6.6"),
    CVE66118_HYPEROS4("CVE-2026-98260 · 6.6.118 (HyperOS 4)", "libk66118.so", listOf("run"), "android15-6.6"),
    CVE66118_ANNIBALE("CVE-2026-98260 · 6.6.118 (Annibale)", "libk66118.so", listOf("run"), "android15-6.6"),
    CVE61157(
        "CVE-2026-98260 · 6.1.157 (OnePlus 12)",
        "libk61157.so",
        listOf("ksu"),
        null,
        needsPayloadCmd = true,
    ),
}

data class SharkUiState(
    val kernelRelease: String = "",
    val deviceModel: String = "",
    val chain: SharkChain? = null,
    val supportNote: String? = null,
    val shizukuStatus: ShizukuStatus = ShizukuStatus.NOT_RUNNING,
    val running: Boolean = false,
    val logs: List<String> = emptyList(),
    val exitCode: Int? = null,
    val finished: Boolean = false,
    val success: Boolean = false,
)

/**
 * Drives the vendored Shark-en exploit runners (shark/exploit) for the
 * no-unlock, temporary-root method. The runners run as the shell user through
 * Shizuku's user service and load AgnesSU's own ksud late-load (embedded
 * kernelsu.ko) - see shark/README.md for the environment contract.
 */
class SharkRepository(
    private val context: Context,
    private val shizukuRunner: ShizukuExploitRunner,
) {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val _state = MutableStateFlow(SharkUiState())
    val state: StateFlow<SharkUiState> = _state.asStateFlow()

    init {
        shizukuRunner.init()
        scope.launch {
            shizukuRunner.status.collect { status ->
                _state.update { it.copy(shizukuStatus = status) }
            }
        }
    }

    fun refresh() {
        shizukuRunner.refreshStatus()
        val release = kernelRelease()
        val model = deviceModel()
        val resolved = resolveChain(release)
        val nativeDir = context.applicationInfo.nativeLibraryDir
        val runnerPresent = resolved != null && File(nativeDir, resolved.runner).isFile
        val supportNote = when {
            isBlockedDevice() -> context.getString(R.string.shark_unsupported_blocked)
            resolved == null -> context.getString(R.string.shark_unsupported_kernel)
            !runnerPresent -> context.getString(R.string.shark_runner_missing)
            else -> null
        }
        _state.update { current ->
            current.copy(
                kernelRelease = release,
                deviceModel = model,
                chain = if (supportNote == null) resolved else null,
                supportNote = supportNote,
            )
        }
    }

    fun requestShizukuPermission() {
        shizukuRunner.init()
        shizukuRunner.requestPermission(300)
        shizukuRunner.refreshStatus()
    }

    fun clearLog() {
        _state.update { it.copy(logs = emptyList(), exitCode = null, finished = false, success = false) }
    }

    fun run() {
        val snapshot = _state.value
        val chain = snapshot.chain ?: return
        if (snapshot.running || snapshot.shizukuStatus != ShizukuStatus.READY) return
        _state.update {
            it.copy(running = true, logs = emptyList(), exitCode = null, finished = false, success = false)
        }
        scope.launch {
            val nativeDir = context.applicationInfo.nativeLibraryDir
            val pkg = context.packageName
            val cmd = (listOf(File(nativeDir, chain.runner).absolutePath) + chain.args).toTypedArray()
            val env = buildList {
                add("PATH=/system/bin:/system/xbin:/data/adb/ksu/bin")
                add("HOME=/")
                add("PYB110_DIR=" + nativeDir)
                add("PYB110_MANAGER=agnessu")
                add("PYB110_MANAGER_PKG=" + pkg)
                add("PYB110_LATE_LOAD=1")
                add("PYB110_UNLOAD_GUARD=0")
                add("PYB110_GATE=0")
                add("PYB110_SOFT_REBOOT=0")
                add("PYB110_DISABLE_ANTIROOT=0")
                add("PYB110_SUSFS=0")
                add("PYB110_VFS=0")
                add("PYB110_UNIVERSAL=0")
                add("PYB110_UNIVERSAL_KSUD=" + nativeDir + "/libksud.so")
                add("PYB110_FILES_DIR=" + context.filesDir.absolutePath)
                add("PYB110_SUSFS_KO=")
                add("PYB110_VFS_KO=")
                chain.kmi?.let { add("PYB110_KMI=" + it) }
                if (chain.needsPayloadCmd) {
                    add("PAYLOAD_CMD=sh /data/local/tmp/ksu_stage.sh " + pkg)
                }
            }.toTypedArray()

            val result = runCatching {
                shizukuRunner.runSharkProcess(cmd, env, nativeDir) { line -> appendLog(line) }
            }.getOrElse { throwable ->
                appendLog("<error> " + (throwable.message ?: throwable.javaClass.simpleName))
                ShizukuExploitRunner.ExploitResult(exitCode = -1, logs = emptyList())
            }
            val success = result.exitCode == 0 && result.logs.any { it.contains("DONE") }
            val tail = if (success) {
                context.getString(R.string.shark_success)
            } else {
                context.getString(R.string.shark_failed, result.exitCode)
            }
            appendLog(tail)
            _state.update {
                it.copy(
                    running = false,
                    finished = true,
                    exitCode = result.exitCode,
                    success = success,
                )
            }
        }
    }

    private fun appendLog(line: String) {
        _state.update { current -> current.copy(logs = (current.logs + line).takeLast(600)) }
    }

    private fun kernelRelease(): String = runCatching { Os.uname().release }.getOrDefault("")

    private fun deviceModel(): String =
        listOf(Build.MANUFACTURER, Build.MODEL)
            .filter { it.isNotBlank() }
            .joinToString(" ")

    private fun identity(): String =
        (Build.MODEL + " " + Build.DEVICE + " " + Build.PRODUCT).uppercase()

    private fun isBlockedDevice(): Boolean = identity().contains("KUNZITE")

    private fun resolveChain(release: String): SharkChain? {
        val mapped = PROFILE_BY_RELEASE[release] ?: return null
        return when (mapped) {
            SharkChain.CVE66118_HYPEROS4 -> resolveHyperOs4Variant()
            SharkChain.CVE66118 -> resolveOnePlus13Variant()
            else -> mapped
        }
    }

    private fun resolveOnePlus13Variant(): SharkChain {
        val id = identity()
        return if (id.contains("X8") || id.contains("X8PRO")) {
            SharkChain.CVE66118_X8PROMAX
        } else {
            SharkChain.CVE66118
        }
    }

    private fun resolveHyperOs4Variant(): SharkChain {
        val id = identity()
        return when {
            id.contains("ANNIBALE") -> SharkChain.CVE66118_ANNIBALE
            id.contains("ONYX") || id.contains("F7") -> SharkChain.CVE66118_F7
            id.contains("PAD MINI") || id.contains("PADMINI") || id.contains("TURNER") ->
                SharkChain.CVE66118_PADMINI
            id.contains("RODIN") || id.contains("X7") -> SharkChain.CVE66118_X7PRO
            else -> SharkChain.CVE66118_HYPEROS4
        }
    }

    private companion object {
        /**
         * Kernel release -> chain table from Shark-en, limited to the runners
         * AgnesSU ships. Unlisted releases (including the vivo/CPH and the
         * closed-source 6.1.157 variants) resolve to null = unsupported.
         */
        val PROFILE_BY_RELEASE: Map<String, SharkChain> = mapOf(
            "6.18.21-android17-5-gf957accaf563-ab15926176-4k" to SharkChain.CVE61821,
            "6.18.21-android17-5-g7fcbffcad3e1-ab16353812-4k" to SharkChain.CVE61821,
            "6.18.21-android17-5-g73d8f0bd19e0-ab16191870-4k" to SharkChain.CVE61821,
            "6.18.21-android17-5-gedb80646c73d-ab16663371-4k" to SharkChain.CVE61821,
            "6.18.21-android17-5-g1d099fcb35e0-abogki540753930-4k" to SharkChain.CVE61821,
            "6.18.21-android17-5-g284297031c53-abogki555938958-4k" to SharkChain.CVE61821_P,
            "6.18.21-android17-5-g284297031c53-abogki553682993-4k" to SharkChain.CVE61821_P553,
            "6.18.21-android17-5-g805aa6adea19-abogki576585092-4k" to SharkChain.CVE61821_G805,
            "6.18.21-android17-5-g805aa6adea19-abogki565292102-4k" to SharkChain.CVE61821_G805B,
            "6.12.69-android16-6-g242e1a07f878-ab15865446-4k" to SharkChain.CVE61269,
            "6.12.69-android16-6-g5fd39602326e-ab16372235-4k" to SharkChain.CVE61269,
            "6.12.69-android16-6-g586bfab1b9c5-abogki536749445-4k" to SharkChain.CVE61269,
            "6.12.69-android16-6-g014ca48a80ee-ab15889839-4k" to SharkChain.CVE61269_NOTE15,
            "6.12.69-android16-6-g0a1dc0413ec7-ab16271006-4k" to SharkChain.CVE61269_NOTE15,
            "6.12.30-android16-5-g6e872b4863d6-ab13847919-4k" to SharkChain.CVE61269,
            "6.12.38-android16-5-g844001fb8721-ab14552068-4k" to SharkChain.CVE61238,
            "6.12.58-android16-6-g7704a1ae279b-ab15213644-4k" to SharkChain.CVE61258,
            "6.12.58-android16-6-g925a103d123c-ab15898589-4k" to SharkChain.CVE61258,
            "6.6.118-android15-8-g9bc34d5b0c79-abogki537459655-4k" to SharkChain.CVE66118,
            "6.6.118-android15-8-gf72a02f47f4b-abogki551678766-4k" to SharkChain.CVE66118,
            "6.6.118-android15-8-ge56cf6b09cca-ab15511674-4k" to SharkChain.CVE66118,
            "6.6.118-android15-8-gc4127a25dcf3-ab15863337-4k" to SharkChain.CVE66118,
            "6.6.118-android15-8-g0908354dac1b-ab16143355-4k" to SharkChain.CVE66118_HYPEROS4,
            "6.6.118-android15-8-gb1422e39c313-abogki552867473-4k" to SharkChain.CVE66118,
            "6.6.118-android15-8-gb9cc6ec16bc8-abogki536571621-4k" to SharkChain.CVE66118,
            "6.6.118-android15-8-gc901ea41aa32-ab15981388-4k" to SharkChain.CVE66118,
            "6.6.127-android15-8-abA566BXXSFDZK1-4k" to SharkChain.CVE66118,
            "6.6.127-android15-8-g94150e51ff28-ab16242081-4k" to SharkChain.CVE66118,
            "6.1.157-android14-11-o-g3d5d51510424" to SharkChain.CVE61157,
            "6.1.157-android14-11-o-ge6e1b4945763" to SharkChain.CVE61157,
        )
    }
}
