# Shark exploit runners (vendored)

Source: [kpgc10kai/Shark-en](https://github.com/kpgc10kai/Shark-en) — the
English fork of Yunnijian/Shark, a one-click temporary-root tool for locked
bootloaders. Only the on-device exploit runners are vendored here; the
Shark-en app/UI and kernel modules are not.

License: GPL-3.0 (see `LICENSE` / `NOTICE`; the upstream README is kept as
`UPSTREAM_README.md` for reference).

## What is included

- `exploit/rust-kplant` — non-vivo CVE-2026-98260 runners (6.12.69, 6.12.38,
  6.12.58, 6.6.118). Built from `exploit/src/*.c` + `plant_core.inc`.
- `exploit/rust-k61821` — CVE-2026-98260 6.18.21 runners; `PLANT_SRC`
  selects the OnePlus/Xiaomi port (`K61821_plant.c`, `K61821P_plant.c`,
  `K61821P553_plant.c`, `K61821G805_plant.c`, `K61821G805B_plant.c`).
- `exploit/src` — the C plants (kept complete; vivo-only C files are dormant
  because those features are not built).
- `build_runners.sh` — builds the nine runner binaries into
  `manager/app/src/main/jniLibs/arm64-v8a/` (CI: `build-shark-runners.yml`).

Not included / not supported by AgnesSU:

- vivo X300 Pro/Ultra (`v2502`, `v2562`) and CPH2841 runners: their plant
  loads the manager's own `.ko` by calling `ksud debug extract-binary`, which
  AgnesSU's ksud does not provide. Their bundled payload images are not
  vendored.
- The closed-source 6.1.157 variant runners (`libkace5`, `libflourite`,
  `libnote14pro`, `liblapis`, `libpadgo2`, `libxiaomi14tpro`,
  `libop12g00d`, `libk61157k80`) and `libk61821r` hard-code the KernelSU
  package and cannot drive AgnesSU. The base 6.1.157 runner
  (`libk61157.so`, prebuilt from Shark-en) honours `PYB110_MANAGER_PKG` and
  is shipped as-is for the OnePlus 12 stock profile.

## AgnesSU patch (kept minimal)

Both Rust runners gained the AgnesSU manager mapping:

```
"agnessu" => "com.agnessu.yakayn"
```

`rust-kplant` also treats `com.agnessu.yakayn` like its BakaSU parent:
`allow_shell=1` module parameter and the vivo crown workaround list. The C
plants are untouched; they receive the package via `PYB110_MANAGER_PKG`.

Both runners also prefer a non-empty `PYB110_MANAGER_PKG` over the hardcoded
table, so spoofed AgnesSU builds (random applicationId) and future renames
work without rebuilding the binaries.

The compiled runners are committed under
`manager/app/src/main/jniLibs/arm64-v8a/libk*.so` (built by the
`Build Shark Runners` workflow).

## Manager contract used by the app

The manager passes (see `SharkRepository.kt`):

- `PYB110_DIR` = manager nativeLibraryDir, `PYB110_FILES_DIR` = app files dir
- `PYB110_MANAGER=agnessu`, `PYB110_MANAGER_PKG=com.agnessu.yakayn`
- `PYB110_LATE_LOAD=1`, `PYB110_UNLOAD_GUARD=0`, `PYB110_GATE=0`
- `PYB110_SOFT_REBOOT=0`, `PYB110_DISABLE_ANTIROOT=0`
- `PYB110_SUSFS=0`, `PYB110_VFS=0`, `PYB110_UNIVERSAL=0`
- for the CVE61157 family: `PAYLOAD_CMD=sh /data/local/tmp/ksu_stage.sh com.agnessu.yakayn`

The runners exec `nativeLibraryDir/libksud.so late-load --kmi <kmi>
--allow-shell --package-name com.agnessu.yakayn`; AgnesSU's ksud embeds the
`<kmi>_kernelsu.ko` images, so no extra `.ko` assets are needed.
`libk61157.so` locates `libksud.so` through `PYB110_MANAGER_PKG`.
