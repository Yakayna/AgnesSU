package com.agnessu.yakayn.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.add
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.twotone.Block
import androidx.compose.material.icons.twotone.Info
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import com.agnessu.yakayn.R
import com.agnessu.yakayn.data.shark.SharkRepository
import com.agnessu.yakayn.data.shizuku.ShizukuStatus
import com.agnessu.yakayn.ui.component.WarningCard
import com.agnessu.yakayn.ui.component.settings.AppBackButton
import com.agnessu.yakayn.ui.component.settings.SegmentedColumn
import com.agnessu.yakayn.ui.component.settings.SettingsBaseWidget
import com.agnessu.yakayn.ui.navigation.LocalNavigator
import org.koin.compose.koinInject

/**
 * Shark one-click root (vendored Shark-en runners): kernel exploit + AgnesSU
 * ksud late-load, temporary until the next reboot. Requires Shizuku.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SharkScreen() {
    val repository = koinInject<SharkRepository>()
    val navigator = LocalNavigator.current
    val state by repository.state.collectAsState()

    LaunchedEffect(Unit) { repository.refresh() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.shark_page_title)) },
                navigationIcon = {
                    AppBackButton(onClick = { navigator.pop() })
                },
                windowInsets = TopAppBarDefaults.windowInsets.add(WindowInsets(left = 12.dp)),
            )
        },
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 20.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            WarningCard(
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.errorContainer,
                message = stringResource(R.string.shark_warning_body),
            )

            SegmentedColumn(title = stringResource(R.string.shark_section_device)) {
                item {
                    SettingsBaseWidget(
                        icon = Icons.TwoTone.Info,
                        iconSize = 18.dp,
                        title = stringResource(R.string.shark_device_model),
                        description = state.deviceModel.ifBlank { "-" },
                    )
                }
                item {
                    SettingsBaseWidget(
                        icon = Icons.TwoTone.Info,
                        iconSize = 18.dp,
                        title = stringResource(R.string.shark_device_kernel),
                        description = state.kernelRelease.ifBlank { "-" },
                    )
                }
                item {
                    SettingsBaseWidget(
                        icon = Icons.TwoTone.Info,
                        iconSize = 18.dp,
                        title = stringResource(R.string.shark_device_chain),
                        description = state.chain?.label ?: stringResource(R.string.shark_unsupported_short),
                    )
                }
            }

            val supportNote = state.supportNote
            if (state.chain == null && supportNote != null) {
                WarningCard(
                    modifier = Modifier.fillMaxWidth(),
                    color = MaterialTheme.colorScheme.errorContainer,
                    message = supportNote,
                )
            }

            SegmentedColumn(title = stringResource(R.string.shark_section_shizuku)) {
                item {
                    val shizukuText = when (state.shizukuStatus) {
                        ShizukuStatus.READY -> stringResource(R.string.shark_shizuku_ready)
                        ShizukuStatus.PERMISSION_REQUIRED ->
                            stringResource(R.string.shark_shizuku_permission_required)
                        ShizukuStatus.NOT_RUNNING -> stringResource(R.string.shark_shizuku_not_running)
                    }
                    SettingsBaseWidget(
                        icon = Icons.TwoTone.Block,
                        iconSize = 18.dp,
                        title = stringResource(R.string.shark_section_shizuku),
                        description = shizukuText,
                        onClick = {
                            if (state.shizukuStatus == ShizukuStatus.PERMISSION_REQUIRED) {
                                repository.requestShizukuPermission()
                            } else {
                                repository.refresh()
                            }
                        },
                    )
                }
            }

            Button(
                onClick = { repository.run() },
                enabled = state.chain != null &&
                    state.shizukuStatus == ShizukuStatus.READY &&
                    !state.running,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(
                    stringResource(
                        if (state.running) R.string.shark_running else R.string.shark_start,
                    ),
                )
            }

            val exitCode = state.exitCode
            if (state.finished && exitCode != null) {
                WarningCard(
                    modifier = Modifier.fillMaxWidth(),
                    color = if (state.success) {
                        MaterialTheme.colorScheme.primaryContainer
                    } else {
                        MaterialTheme.colorScheme.errorContainer
                    },
                    message = if (state.success) {
                        stringResource(R.string.shark_success) + " " + stringResource(R.string.shark_reboot_hint)
                    } else {
                        stringResource(R.string.shark_failed, exitCode)
                    },
                )
            }

            SegmentedColumn(title = stringResource(R.string.shark_section_log)) {
                item {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerHigh,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier
                                .heightIn(min = 120.dp, max = 320.dp)
                                .padding(12.dp)
                                .verticalScroll(rememberScrollState()),
                        ) {
                            Text(
                                text = if (state.logs.isEmpty()) {
                                    stringResource(R.string.shark_log_empty)
                                } else {
                                    state.logs.joinToString("\n")
                                },
                                fontFamily = FontFamily.Monospace,
                                style = MaterialTheme.typography.bodySmall,
                            )
                        }
                    }
                }
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        TextButton(onClick = { repository.refresh() }) {
                            Text(stringResource(R.string.shark_refresh))
                        }
                        TextButton(onClick = { repository.clearLog() }) {
                            Text(stringResource(R.string.shark_clear_log))
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
