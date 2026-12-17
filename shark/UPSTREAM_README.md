<h1 align="center"><img src="docs/images/app-icon.png" width="56" height="56" align="absmiddle" alt="Shark-en"> Shark-en</h1>

<p align="center"><b>One-click temporary root and manager-switching tool for multiple Android devices</b></p>

> [!IMPORTANT]
> **New device support requests are closed.**
>
> - Due to limited availability, no new requests beyond the issues already registered will be accepted.
> - Any new device request opened as an issue will be closed immediately.
> - Requests sent via Telegram will be ignored and deleted.
> - Future kernel updates will only cover the following devices:
>   - OnePlus 12
>   - OnePlus 13
>   - OnePlus 15
>   - OnePlus 16
>   - Find X9 Ultra

> [!WARNING]
> **Find X9 Ultra 17.0.2.300 test build — testers wanted**
>
> If you have Find X9 Ultra on ColorOS 17.0.2.300 with kernel
> `6.12.69-android16-6-gb1d12d482d76-ab16966461-4k`, please test the
> [Shark-en 2.6.2 test build](https://github.com/kpgc10kai/Shark-en/releases/tag/Shark-en_2.6.2).
>
> This is a test build for that firmware only, not a stable release. Do not use
> it on other Find X9 Ultra kernels or other devices; use 2.6.1 stable instead.
> The test build has versionCode 20602 (2.6.1 is 20601); uninstall it before
> installing 2.6.1.

<p align="center">
  <a href="https://github.com/kpgc10kai/Shark-en/releases"><img src="docs/badges/release-2.6.1.svg" alt="Release"></a>
  <a href="LICENSE"><img src="docs/badges/license.svg" alt="License"></a>
  <img src="docs/badges/android.svg" alt="Android">
  <img src="docs/badges/kotlin.svg" alt="Kotlin">
  <img src="docs/badges/compose.svg" alt="Compose">
  <img src="docs/badges/kernel-2.6.0.svg" alt="Kernel">
</p>

> **Unofficial English fork of [Yunnijian/Shark](https://github.com/Yunnijian/Shark).**
> Upstream removed its source repository in November 2026 and now publishes
> binaries and update notes in
> [Yunnijian/Shark-Releases](https://github.com/Yunnijian/Shark-Releases)
> (releases only, no source). This fork continues from the last synced source
> (v2.5.1) and follows that releases page: app features and new kernel profiles
> are ported from the published APKs, and each fork release states which
> upstream version it tracks. Source-level sync with upstream is no longer
> possible.
>
> No warranty. Only use it on devices you own, and read
> [Switching between the upstream and this fork](#switching-between-the-upstream-and-this-fork)
> before installing.
>
> **This English fork is distributed as `Shark-en` from release 2.5.2 onward.
> The upstream project remains [Yunnijian/Shark](https://github.com/Yunnijian/Shark);
> Shark-en is an independent derivative, not an official upstream build.**

Shark-en supports OnePlus, OPPO, Realme, and other devices, with no BL unlock
required; all you need to begin is adb shell. Through Stellar or Shizuku, the app
drives the on-device exploit, gains temporary kernel privileges, then loads the LKM
for the selected manager, ultimately providing a KernelSU, KernelSU Next, BakaSU,
SukiSU Ultra, SukiSU Nova, YukiSU, or FinaSU root environment.

## Interface

<table align="center">
  <tr>
    <td align="center"><img src="docs/screenshots/app-home.jpg" width="180" alt="Home"><br><sub><b>Home</b></sub></td>
    <td align="center"><img src="docs/screenshots/app-manager-dropdown.jpg" width="180" alt="Root manager"><br><sub><b>Root manager</b></sub></td>
    <td align="center"><img src="docs/screenshots/app-extras.jpg" width="180" alt="Extras"><br><sub><b>Extras</b></sub></td>
  </tr>
  <tr>
    <td align="center"><img src="docs/screenshots/kernelsu-manager.jpg" width="180" alt="KernelSU manager"><br><sub><b>KernelSU</b></sub></td>
    <td align="center"><img src="docs/screenshots/app-about.jpg" width="180" alt="About"><br><sub><b>About</b></sub></td>
    <td align="center"><img src="docs/screenshots/app-manual.jpg" width="180" alt="Manual"><br><sub><b>Manual</b></sub></td>
  </tr>
</table>

## Current stable (2.6.1)

`Shark-en_2.6.1` is the current stable release. Verified devices and exact
kernel strings are in [Supported devices](#supported-devices); only
3/3-verified profiles are stable.

2.6.1 brings the X300 Ultra OriginOS 17.1.7.6 chain (CVE-2026-99491)<br>and keeps OnePlus 16 (PYB110) on ColorOS 17.0.2.301:

```text
6.18.21-android17-5-g5489049a8442-ab16881216-4k
```

It uses the upstream `libk61821r.so` engine for
`CVE-2026-99491-6.18 real_cred`. Three consecutive cold boots reached
`uid=0(root)` with `context=u:r:ksu:s0`; `late-load rc=0` and the KernelSU
module loaded, with SELinux restored to Enforcing afterwards.

Stable download:

<https://github.com/kpgc10kai/Shark-en/releases/tag/v2.6.1>

Experimental test builds are pre-release APK assets and Actions artifacts,
never stable releases:

<https://github.com/kpgc10kai/Shark-en/actions/workflows/experimental-build.yml>

Experimental and not stable: Xiaomi Pad 8, POCO X8 Pro Max, and
OnePlus Pad Go 2 (test build only). Do not reuse one device's runner or
offsets for another kernel profile.

## Supported devices

> Grouped by brand, then by device name within each brand.

| Brand | Device | System | Full kernel version |
| --- | --- | --- | --- |
| OnePlus | OnePlus 12 (CPH2573) | ColorOS 17 | `6.1.157-android14-11-o-g3d5d51510424` — 3/3 clean-boot verified ([notes](ports/op12-61157/README.md)) |
| OnePlus | OnePlus 12 (PJD110, CN) | ColorOS 17 | `6.1.157-android14-11-o-ge6e1b4945763` — same profile as CPH2573; all derived offsets/sites/symbols match; mapped in 2.5.25, 3/3 pending |
| OnePlus | OnePlus 13 (CPH2649, CPH2653) | ColorOS 17 | `6.6.118-android15-8-gc4127a25dcf3-ab15863337-4k` — verified on-device ([notes](ports/op13-66118/README.md)) |
| OnePlus | OnePlus 13 (PJZ110, CN) | ColorOS 17 | `6.6.118-android15-8-gb1422e39c313-abogki552867473-4k` — profile available (CVE66118); 3/3 pending |
| OnePlus | OnePlus 13R (CPH2691, `CPH2691_17.0.0.105`) | ColorOS 17 | `6.1.157-android14-11-o-gaf313efe1149` — **verified 3/3, stable** |
| OnePlus | OnePlus 15 (PLK110, CPH2745, CPH2747 GLO/EU) | ColorOS 17 | `6.12.69-android16-6-g242e1a07f878-ab15865446-4k`<br>`6.12.69-android16-6-g5fd39602326e-ab16372235-4k`<br>`6.12.58-android16-6-g925a103d123c-ab15898589-4k` — profile available; 3/3 pending |
| OnePlus | OnePlus 15T (PLZ110) | ColorOS 17 | `6.12.69-android16-6-g242e1a07f878-ab15865446-4k`<br>`6.12.69-android16-6-g5fd39602326e-ab16372235-4k` |
| OnePlus | OnePlus 16 (PYB110) | ColorOS 17 | `6.18.21-android17-5-gf957accaf563-ab15926176-4k`<br>`6.18.21-android17-5-g7fcbffcad3e1-ab16353812-4k` — profile available; 3/3 pending<br>`6.18.21-android17-5-g5489049a8442-ab16881216-4k` — **verified 3/3, stable** (2.6.1) |
| OnePlus | OnePlus Ace5 (PKG110, `PKG110_17.0.0.105`) | ColorOS 17 | `6.1.157-android14-11-o-g7cdd565ce1ed` — **verified 3/3, stable** |
| OnePlus | OnePlus Ace5 Pro (PKR110) | ColorOS 17 | `6.6.118-android15-8-g9bc34d5b0c79-abogki537459655-4k` |
| OnePlus | OnePlus Ace6 (PLQ110) | ColorOS 17 | `6.6.118-android15-8-g9bc34d5b0c79-abogki537459655-4k`<br>`6.6.118-android15-8-gb1422e39c313-abogki552867473-4k` |
| OnePlus | OnePlus Ace6 Ultra (PMB110) | ColorOS 17 | `6.12.69-android16-6-g242e1a07f878-ab15865446-4k`<br>`6.12.69-android16-6-g5fd39602326e-ab16372235-4k` |
| OnePlus | OnePlus Ace6T (PLR110) | ColorOS 17 | `6.12.69-android16-6-g242e1a07f878-ab15865446-4k`<br>`6.12.69-android16-6-g5fd39602326e-ab16372235-4k`<br>`6.12.38-android16-5-g844001fb8721-ab14552068-4k` |
| OnePlus | OnePlus Ace7 (PYF110) | ColorOS 17 | `6.12.69-android16-6-g242e1a07f878-ab15865446-4k`<br>`6.12.69-android16-6-g5fd39602326e-ab16372235-4k` |
| OnePlus | OnePlus Ace7 Pro (PMS110) | ColorOS 17 | `6.12.69-android16-6-g242e1a07f878-ab15865446-4k`<br>`6.12.69-android16-6-g5fd39602326e-ab16372235-4k` |
| OnePlus | OnePlus Pad Go 2 (OPD2504) | ColorOS 16 / Android 16 | `6.1.157-android14-11-o-g0d62917f9b14` — **experimental 1/3**, test build 9026; do not treat as stable |
| OnePlus | OnePlus Pad2 Pro (OPD2413) | ColorOS 17 | `6.6.118-android15-8-gc4127a25dcf3-ab15863337-4k` |
| OnePlus | OnePlus Pad3 Pro (OPD2513) | ColorOS 16/17 | `6.12.69-android16-6-g242e1a07f878-ab15865446-4k`<br>`6.12.69-android16-6-g5fd39602326e-ab16372235-4k`<br>`6.12.58-android16-6-g7704a1ae279b-ab15213644-4k` |
| OPPO | OPPO Find N5 (PKH110) | ColorOS 17 | `6.6.118-android15-8-gc4127a25dcf3-ab15863337-4k` |
| OPPO | OPPO Find X10 (PMW110) | ColorOS 17 | `6.12.69-android16-6-g242e1a07f878-ab15865446-4k`<br>`6.12.69-android16-6-g5fd39602326e-ab16372235-4k` |
| OPPO | OPPO Find X10 Pro Max (PMX110) | ColorOS 17 | `6.18.21-android17-5-gf957accaf563-ab15926176-4k` |
| OPPO | OPPO Find X8 Ultra (PKJ110) | ColorOS 17 | `6.6.118-android15-8-g9bc34d5b0c79-abogki537459655-4k` |
| OPPO | OPPO Find X9 (OPG07, JP au `OPG07_16.0.10.601(EX01)`) | ColorOS 16 | `6.12.58-android16-6-g925a103d123c-ab15898589-4k` — **verified 3/3, stable**; constants from the device's own 16.0.10.601 boot image ([notes](ports/opg07-61258/README.md)) |
| OPPO | OPPO Find X9 (PLJ110) | ColorOS 17 | `6.12.69-android16-6-g242e1a07f878-ab15865446-4k`<br>`6.12.69-android16-6-g5fd39602326e-ab16372235-4k` |
| OPPO | OPPO Find X9 Pro (PLG110) | ColorOS 17 | `6.12.69-android16-6-g242e1a07f878-ab15865446-4k`<br>`6.12.69-android16-6-g5fd39602326e-ab16372235-4k` |
| OPPO | OPPO Find X9 Ultra (PMA110, CPH2841 IN/MY) | ColorOS 17 | `6.12.69-android16-6-g242e1a07f878-ab15865446-4k`<br>`6.12.69-android16-6-g5fd39602326e-ab16372235-4k` — profile available; 3/3 pending |
| OPPO | OPPO Find X9s Pro (PME110EX) | ColorOS 17 | `6.12.69-android16-6-g242e1a07f878-ab15865446-4k`<br>`6.12.69-android16-6-g5fd39602326e-ab16372235-4k` |
| OPPO | OPPO K13 Turbo Pro (PLE110) | ColorOS 17 | `6.6.118-android15-8-g9bc34d5b0c79-abogki537459655-4k` |
| OPPO | OPPO K15 Pro+ (PMG110) | ColorOS 17 | `6.6.118-android15-8-g9bc34d5b0c79-abogki537459655-4k` |
| OPPO | OPPO Pad 5 Pro (OPD2511) | ColorOS 17 | `6.12.69-android16-6-g242e1a07f878-ab15865446-4k`<br>`6.12.69-android16-6-g5fd39602326e-ab16372235-4k` |
| OPPO | OPPO Pad Mini (OPD2515) | ColorOS 16/17 | `6.12.69-android16-6-g242e1a07f878-ab15865446-4k`<br>`6.12.69-android16-6-g5fd39602326e-ab16372235-4k`<br>`6.12.58-android16-6-g7704a1ae279b-ab15213644-4k` |
| OPPO | OPPO Pad4 Pro (OPD2409) | ColorOS 17 | `6.6.118-android15-8-gc4127a25dcf3-ab15863337-4k` |
| OPPO | OPPO Reno15 5G (CPH2825) | ColorOS 16 / 17 beta | `6.6.118-android15-8-gc4127a25dcf3-ab15863337-4k` |
| Realme | Realme 15 Pro 5G (RMX5101) | ColorOS 17 | `6.6.118-android15-8-gc4127a25dcf3-ab15863337-4k` — **verified 3/3, stable** |
| Realme | Realme GT8 (RMX6699) | ColorOS 17 | `6.6.118-android15-8-g9bc34d5b0c79-abogki537459655-4k` |
| Realme | Realme GT8 Pro (RMX5200) | ColorOS 17 | `6.12.69-android16-6-g242e1a07f878-ab15865446-4k`<br>`6.12.69-android16-6-g5fd39602326e-ab16372235-4k` |
| Realme | Realme Neo8 (RMX8899) | ColorOS 16/17 | `6.12.38-android16-5-g844001fb8721-ab14552068-4k`<br>`6.12.69-android16-6-g242e1a07f878-ab15865446-4k`<br>`6.12.69-android16-6-g5fd39602326e-ab16372235-4k` |
| HONOR | HONOR 600 (VKJ-NX9) | MagicOS 11 / Android 17 | `6.6.118-android15-8-gc901ea41aa32-ab15981388-4k` |
| vivo | vivo X300 Pro (PD2502 / V2502A) | OriginOS 7 / Android 17 | `6.12.58-android16-6-g7dd0640b94c9-abogki583693127-4k` — **verified 3/3, stable** on the merged runner (canonical `8614b7d4…`; PD2502_A_17.1.13.6.W10) ([notes](ports/v2502/README.md)) |
| vivo | vivo X300 Ultra (V2562) | OriginOS 16 / 17 | `6.12.58-android16-6-g09eda8c8505a-ab15950084-4k` (17.1.6.41) — **CVE-2026-99491 chain, verified 3/3 cold boots**<br>`6.12.58-android16-6-ga0924fec0959-ab16880834-4k` (17.1.7.6) — same chain, **verified 7/7 app-driven cold boots** ([notes](ports/v2562/README.md)) |
| POCO | POCO F7 (onyx) | HyperOS 4 | `6.6.118-android15-8-g0908354dac1b-ab16143355-4k` — same kernel string as X7 Pro, **separate device; verified 3/3, stable** |
| POCO | POCO F8 Pro (annibale) | HyperOS 4 | `6.6.118-android15-8-g0908354dac1b-ab16143355-4k` — **verified 3/3, stable** |
| POCO | POCO M8 5G (kunzite) | HyperOS 4 / Android 17 | `6.6.118-android15-8-gc4127a25dcf3-ab15863337-4k` — **verified 3/3, stable** |
| POCO | POCO M8 Pro 5G (flourite, OS3.0.308) | HyperOS 3 / Android 16 | `6.1.157-android14-11-g78a0a76cd7b7-ab15497637` — **verified 3/3, stable** ([notes](ports/flourite-308-61157/README.md)) |
| POCO | POCO M8 Pro 5G (flourite) | HyperOS 4 / Android 17 | `6.1.157-android14-11-g14047afecd8b-ab16012876` — **verified 3/3, stable** ([notes](ports/flourite-61157/README.md)) |
| POCO | POCO X7 Pro | HyperOS 4 | `6.6.118-android15-8-g0908354dac1b-ab16143355-4k` — **verified 3/3, stable** ([notes](ports/xiaomi-hyperos4-66118/README.md)) |
| POCO | POCO X8 Pro Max | HyperOS 4 | `6.6.118-android15-8-gc4127a25dcf3-ab15863337-4k` — same as OP13 kernel string, **separate device; experimental** ([notes](ports/pocox8max-66118/README.md)) |
| Redmi | Redmi K80 (zorn) | HyperOS 4 / Android 17 | `6.1.157-android14-11-g2de7246565ac-mi` — **verified 3/3, stable** (OS4.0.3.0.XOKCNXM) ([notes](ports/k80-61157/README.md)) |
| Redmi | Redmi Note 14 4G (tanzanite) | HyperOS 3 / Android 16 | `6.12.30-android16-5-g6e872b4863d6-ab13847919-4k` — **verified 3/3, stable** (OS3.0.303.0.WOGMIXM) ([notes](ports/tanzanite-61230/README.md)) |
| Redmi | Redmi Note 14 Pro 5G / POCO X7 (malachite) | HyperOS 4 / Android 16 | `6.1.157-android14-11-g22bc711aead3-ab15897457` — **verified 3/3, stable**; wait ~2 minutes after boot before One-click ([notes](ports/note14pro-61157/README.md)) |
| Redmi | Redmi Note 15 4G | HyperOS 4 | `6.12.69-android16-6-g0a1dc0413ec7-ab16271006-4k` — **verified 3/3, stable** (OS4.0.8.0.XPGMIXM) ([notes](ports/redmi-note15-61269/README.md)) |
| Redmi | Redmi Note 15 Pro 5G (lapis) | HyperOS 4 / Android 17 | `6.1.157-android14-11-gb3d4cdadf339-ab16160610` — **verified 3/3, stable** |
| Redmi | Redmi Turbo 5 Max (dash) | HyperOS 4 | `6.6.118-android15-8-gb9cc6ec16bc8-abogki536571621-4k` — **verified 3/3, stable** (OS4.0.4.0.XPLCNXM) |
| Xiaomi | Xiaomi 14T Pro (rothko) | HyperOS 4 / Android 17 | `6.1.157-android14-11-g0baf70f2581d-ab15659624` — **verified 3/3, stable** |
| Xiaomi | Xiaomi 15 (dada) | HyperOS 3 / Android 16 | `6.6.118-android15-8-ge56cf6b09cca-ab15511674-4k` — same kernel string as POCO C75, **separate device; verified 3/3, stable** ([notes](ports/xiaomi15-66118/README.md)) |
| Xiaomi | Xiaomi 17T (chagall) | HyperOS 4 / Android 17 | `6.6.118-android15-8-gc4127a25dcf3-ab15863337-4k` — same kernel string as OnePlus 13, **separate device; verified on-device (1 report, OS4.0.6.0.XPTCNXM); 3/3 pending** |
| Xiaomi | Xiaomi 18 Fold (lhasa) | HyperOS 4 / Android 17 | `6.18.21-android17-5-g805aa6adea19-abogki576585092-4k` |
| Xiaomi | Xiaomi 18 Pro (M610BB) | HyperOS 4 / Android 17 | `6.18.21-android17-5-g1d099fcb35e0-abogki540753930-4k` |
| Xiaomi | Xiaomi 18 Pro Max (2611FPNFAG, madrid) | HyperOS 4 / Android 17 | `6.18.21-android17-5-g73d8f0bd19e0-ab16191870-4k` — verified on-device ([notes](ports/xiaomi18promax-61821/README.md)) |
| Xiaomi | Xiaomi Pad 7S Pro (violin) | HyperOS 4 / Android 17 | `6.18.21-android17-5-g284297031c53-abogki553682993-4k` |
| Xiaomi | Xiaomi Pad 8 | HyperOS 4 | `6.6.118-android15-8-g0908354dac1b-ab16143355-4k` — same profile as X7/F7, **separate tablet; experimental** ([notes](ports/xiaomi-pad8-66118/README.md)) |
| Xiaomi | Xiaomi Pad 9 Pro Max (yingtian) | HyperOS 4 / Android 17 | `6.18.21-android17-5-g805aa6adea19-abogki565292102-4k` |
| REDMAGIC | REDMAGIC 12 Pro (NX819J) | RedMagic OS / Android 17 | `6.18.21-android17-5-gedb80646c73d-ab16663371-4k` — **verified 6/6, stable** |
> **Model/kernel note:** Find X10 is `PMW110` (MT6993, 6.12 kernel family);
> Find X10 Pro Max is `PMX110` (MT6995, verified `6.18.21-android17-5-gf957accaf563-ab15926176-4k`).
> The upstream `Find X10（PMX110）` entry mixed the standard name with the
> Pro Max code. Both are now listed separately; the exact PMW110 build still
> needs a device dump to confirm.

### Contributors

Thanks to the testers and reporters who provided clean-boot results, logs,
firmware, and profile work:

| Contributor | Contribution |
| --- | --- |
| [@tandoelijahmiguel10-hue](https://github.com/tandoelijahmiguel10-hue) | Redmi Note 15 4G — 3/3 clean-boot verification ([#33](https://github.com/kpgc10kai/Shark-en/issues/33)) |
| [@pppoplata-cpu](https://github.com/pppoplata-cpu) | POCO F8 Pro — 3/3 clean-boot verification ([#49](https://github.com/kpgc10kai/Shark-en/issues/49)) |
| [@kaungpyer2026-create](https://github.com/kaungpyer2026-create) | Redmi Turbo 5 Max — 3/3 clean-boot verification ([#47](https://github.com/kpgc10kai/Shark-en/issues/47)) |
| [@forcitadel11-bot](https://github.com/forcitadel11-bot) | POCO M8 Pro 5G — 3/3 clean-boot verification ([#30](https://github.com/kpgc10kai/Shark-en/issues/30)) |
| [@HieuTrungMc](https://github.com/HieuTrungMc) | vivo X300 Pro (V2502) — merged-runner retest 3/3 with logs ([gist](https://gist.github.com/HieuTrungMc/058e4846ebb160929a9b0d00feec884c)) |
| [@spiteful-fox](https://github.com/spiteful-fox) | REDMAGIC 12 Pro — 6.18.21 profile and stock boot image ([#42](https://github.com/kpgc10kai/Shark-en/issues/42)) |
| [@Script-jpg-commits-sucidie](https://github.com/Script-jpg-commits-sucidie) | Redmi Note 14 Pro 5G — testing and failure logs ([#41](https://github.com/kpgc10kai/Shark-en/issues/41)) |
| [@lichtlichtlicht](https://github.com/lichtlichtlicht) | Lenovo Legion Y70 — testing and logs ([#45](https://github.com/kpgc10kai/Shark-en/issues/45)) |
| [@vogenia](https://github.com/vogenia) | OPPO Reno 14 5G — full OTA / boot image ([#43](https://github.com/kpgc10kai/Shark-en/issues/43)) |
| [@RAZYAHAHAHAHA](https://github.com/RAZYAHAHAHAHA) | OPPO A5 Pro 5G — firmware identifiers and report ([#50](https://github.com/kpgc10kai/Shark-en/issues/50)) |
| [@huanhoahongso3-collab](https://github.com/huanhoahongso3-collab) | OPPO Reno15 5G — SukiSU Nova working reports ([#8](https://github.com/kpgc10kai/Shark-en/issues/8)) |
| Community report | Xiaomi 18 Pro Max — on-device verification ([notes](ports/xiaomi18promax-61821/README.md)) |
| [@aragonesmj551-byte](https://github.com/aragonesmj551-byte) | Xiaomi Pad 8 / Realme 15 Pro — reports and testing |
| [@dgbg-h](https://github.com/dgbg-h) | Xiaomi 14T Pro — OTA and logs ([#39](https://github.com/kpgc10kai/Shark-en/issues/39)) |
| [@cramqin](https://github.com/cramqin) | Xiaomi 17 — testing ([#34](https://github.com/kpgc10kai/Shark-en/issues/34)) |
| [@chunz19](https://github.com/chunz19) | iQOO 15 — device report ([#26](https://github.com/kpgc10kai/Shark-en/issues/26)) |
| [@Windroid234](https://github.com/Windroid234) | HONOR 600 — on-device verification |
| [@nestchao](https://github.com/nestchao) | Redmi Pad SE 8.7 — community verification ([#6](https://github.com/kpgc10kai/Shark-en/issues/6)) |
| [@nakajimegame](https://x.com/nakajimegame/status/2124641337920348587) | OPPO K15 Pro+ — working report |

## Experimental devices with partial success

> [!WARNING]
> These devices are **not stable**. A 1/3 or 2/3 result is not enough for stable
> support. If you choose to test one, you do so **at your own risk**; expect
> reboots, hangs, or a failed root. The 3/3 clean-boot gate still applies.
>
> Experimental builds are published as **pre-release** assets, not stable
> releases. Download the APK from the link below and verify the SHA-256 before
> installing. These tags are never marked Latest.

| Device | Kernel | Best result | Test build |
| --- | --- | --- | --- |
| OnePlus Pad Go 2 (OPD2504) | `6.1.157-android14-11-g0d62917f9b14` | 1/3 | [APK](https://github.com/kpgc10kai/Shark-en/releases/download/exp-9026-46888782736/Shark-en_2.5.17-exp.apk) — `2.5.17-exp` / 9026<br>`47E4F5AA668044C803D1C67FB7465FBD247A13E3715A61CFA2F5D95D7CB02464` |
| Xiaomi Pad 8 (yupei) | `6.6.118-android15-8-g0908354dac1b-ab16143355-4k` | 1/3 | [APK](https://github.com/kpgc10kai/Shark-en/releases/download/exp-1055-46192360824/Shark-en_2.5.7-exp1.apk) — `2.5.7-exp1`<br>`cbdb49ccc1c3c6fa80ee9d552e22db521a90594ff0aed9f4fdbbf9b1a0355955` |
| OPPO Reno16F (CPH2859) | `6.1.157-android14-11-o-g480d2ac7ac4f` | 1/3, post-run crash | [APK](https://github.com/kpgc10kai/Shark-en/releases/download/exp-9016-46866432337/Shark-en_2.5.16-exp.apk) — `2.5.16-exp` / 9016<br>`E811518C2F7E0FED8998423DDE4550A044458F80A321CE36F8084A6C2C962BCF` |
| Xiaomi 18 Pro (M610BB) | `6.18.21-android17-5-g805aa6adea19-abogki576585092-4k` | 2/3; third boot crash, closed | [APK](https://github.com/kpgc10kai/Shark-en/releases/download/exp-9027-47332238410/Shark-en_2.5.22-exp.apk) — `2.5.22-exp` / 9027<br>`F56E81966A46DCEA3A7E274B046DF518D09FF58A58411F3B87946EF5B8B6FCC8` |
| HONOR Magic7 Pro (PTP-N49) | `6.6.118-android15-8-gc901ea41aa32-ab15981388-4k` | 1/3 (user report; no logs) | no test build recorded — run/SHA not provided |

### Reported successes (not verified by the maintainer)

These are user reports of successful root. They were not verified on a
maintainer-owned device, and the warning above applies unchanged.

| Device | Kernel | Report | Version |
| --- | --- | --- | --- |
| HONOR Magic7 Pro (PTP-N49) | `6.6.118-android15-8-gc901ea41aa32-ab15981388-4k` | 1 successful boot reported; no full Logs | [stable 2.5.22](https://github.com/kpgc10kai/Shark-en/releases/tag/Shark-en_2.5.22) |
| Xiaomi 17 (pudding) | `6.12.69-android16-6-g0a1dc0413ec7-ab16271006-4k` | 3 successes / 14 boots; never 3 consecutive | [stable 2.5.22](https://github.com/kpgc10kai/Shark-en/releases/tag/Shark-en_2.5.22) |
| Redmi Note 15 5G (kunzite) | `6.6.118-android15-8-gc4127a25dcf3-ab15863337-4k` | 3/3 reported with logs; not promoted under the new-request policy | [stable 2.5.23](https://github.com/kpgc10kai/Shark-en/releases/tag/Shark-en_2.5.23) |

## Supported managers

Seven options are supported: KernelSU, KernelSU Next, BakaSU, SukiSU Ultra, SukiSU Nova, YukiSU, and FinaSU.

Manager APKs are not distributed with Shark-en. Normal mode uses the `ksud` inside the
installed manager APK, so **install the manager you intend to use first**.

Custom manager additions require verifiable provenance: an official repository or
release page, the source commit/tag, and the APK signing certificate. Unknown
uploads and re-uploaded APKs are not accepted. See
[docs/manager-handoff.md](docs/manager-handoff.md).

## What it can do

- **One-click root**: After opening the app, no manual exploit selection is
  needed; it uses `uname -r` to automatically match a supported chain: 6.18.21 /
  6.12.69 / 6.12.38 / 6.12.58 / 6.6.118. Two vivo 6.12.58 builds have their
  own chains: the X300 Pro (PD2502) `v2502` chain, verified on its exact
  release, and the X300 Ultra (V2562) `v2562` chain, which runs CVE-2026-99491
  because the 17.1.7.6 OTA patched the 98260 timer chain and the vendor blocks
  `ksud late-load`. The Pro loads its bundled KernelSU-Next LKM; the Ultra
  loads the LKM extracted from the selected manager, except FinaSU, whose
  stock module cannot read its grant store on this device and ships as a
  self-built image instead. All seven managers were verified on the Ultra
  running 17.1.7.6.
  Tap **One-click root** to complete privilege escalation, module installation,
  and manager launch. Temporary root disappears after a reboot; just run it again
  on the next boot.
- **Wireless ADB pairing, no PC**: Pair over Android's Wireless debugging and run
  the root flow on the loopback ADB connection. With the optional accessibility
  helper enabled, Shark-en reads the six-digit pairing code from Settings and
  submits it automatically; otherwise the code can be entered from the pairing
  notification.
- **Wired ADB activation**: Connect USB and run `tools/wired-adb.sh` to start
  the privileged shell through ADB. Shark-en detects it as the Shizuku backend, so
  no Wireless debugging pairing is required.
- **Auto root on boot**: When enabled, the one-click flow runs after boot and the
  result is shown in the log. The app asks for the "Display over other apps"
  permission so it can start from the background; allow Shark-en to auto-start in
  your device's battery/settings screen, or it cannot run after a reboot. If the
  previous automatic attempt never finished (a reboot during the flow), the
  option disables itself to avoid a loop.
- **Seven manager choices**: Pick KernelSU, KernelSU Next, BakaSU, SukiSU Ultra, SukiSU Nova, YukiSU, or
  FinaSU directly from the Root manager dropdown. The app is not tied to a single
  manager; the manager APK must be installed separately, and normal mode uses the
  `ksud` and LKM from that APK.
- **Manager hot-switch**: Supported on 6.18 and 6.12 (not on the vivo X300 Pro or X300 Ultra chains). On the first clean boot,
  select `Dynamic Switching` to load the universal KSU LKM (initially KernelSU);
  afterward, choose the target manager under “Manager hot-switch” in Extras.
  Switching synchronizes the version number, feature, private ioctl, and primary manager,
  and automatically reopens the target manager; no reboot or re-exploitation is
  required.
- **Extras**: On 6.18, **VFS support** loads the VFS provider; on 6.12,
  **SUSFS support** loads SUSFS. Other toggles disable security popups after
  rooting, perform a soft reboot after rooting, and unload the kernel security
  guard. Enable them as needed; a
  failure in one item does not affect root that is already active.
- **vivo X300 Pro (v2502)**: after root, open KernelSU Next and soft reboot
  once (or enable “Soft reboot after rooting”). The Pro chain does not replay
  KernelSU boot stages automatically; the manual soft reboot is what activates
  Vector, Zygisk and module mounts.
- **Logs and history**: Runtime logs scroll in real time. The Logs tab has a
  top-right **Share / Export log** action for the complete live log; each root
  run also saves a complete log to the History page, where it can be viewed,
  deleted, or swiped left to export and share, making it easier to troubleshoot
  failures or keep records.
- **Online updates**: GitHub Releases is checked at startup. When a new version
  is found, it is downloaded in-app, its SHA-256 and APK signature are verified,
  and it is then handed to the system installer.
- **Droidspaces support**: On 6.18, the latest `droidspaces_lkm` module can be
  fetched with one tap and saved to `Download/Shark-en/`, after which it can be flashed
  in the KernelSU manager; the app does not bundle this module.

## Two root methods

### Normal mode

Choose a manager in Root manager; the app uses the `ksud` bundled with that
manager's APK to load its own LKM. This is the manager's native root environment.

In normal mode, changing managers still requires a reboot.

### Dynamic Switching

Select `Dynamic Switching` in Root manager. The app uses the bundled
`libksud_universal.so` to load the universal KSU LKM; the initial manager is KernelSU.

After loading completes, “Manager hot-switch” appears in Extras: open the
dropdown and choose the target manager; the app applies the switch and automatically
reopens the target manager. Switching only changes the manager profile in the kernel;
it does not uninstall modules or reboot.

The universal KO and stock KSU share the same name and hooks, so the first load must
happen on a clean boot with no KSU loaded; hot replacement is not possible once
`kernelsu` is loaded.

## Usage

1. Install the manager APK you want to use. If you plan to use Dynamic Switching,
   installing all seven is recommended.
2. Connect a backend: start Stellar or Shizuku and grant access, tap **Wireless ADB** and pair, or run `tools/wired-adb.sh` over USB (see below).
3. Select a normal manager or `Dynamic Switching` in the Root manager dropdown.
4. Enable the Extras you need.
5. Tap **One-click root** (it becomes **Verify / root again** after a successful run). The exploit prints `DONE` when it finishes.
6. In normal mode, the selected manager opens and asks for root; with Dynamic Switching, select
   the target manager in Extras, and the app switches to it and opens it automatically.

### Wireless ADB pairing

1. Enable **Wireless debugging** in Developer options.
2. Tap **Wireless ADB** in Shark-en. If the accessibility prompt appears, open
   Settings and enable **Shark-en pairing helper**.
3. In Settings, tap **Pair device with pairing code** and keep the dialog open.
4. The helper reads the six-digit code and submits it automatically. If the helper
   is off or the code cannot be read, expand the **Pairing service found**
   notification and enter the code there.
5. Wait for Shark-en to return and show **Wireless ADB authorized**. Pairing
   notifications are cleared on success.

The helper only observes `com.android.settings`; it does not read other apps or
open a network port.

### Wired ADB activation

When USB debugging is available, a PC can start the privileged shell directly;
no Wireless debugging pairing is needed.

1. Enable USB debugging and authorize the PC.
2. Keep Shark-en installed (the app can be in the background).
3. From this repository, run:

```bash
tools/wired-adb.sh
```

The script starts `ShellServer` as the shell user through `app_process`. Shark-en
detects the Shizuku-compatible binder and shows **Shizuku authorized**; the
normal root flow then works over the wired connection.

To run it manually:

```bash
APK=$(adb shell pm path com.shark.kty | sed -n 's/^package://p' | tr -d '\r')
adb shell "CLASSPATH='$APK' setsid app_process /system/bin \
  --nice-name=shark_shell com.shark.kty.shell.ShellServer \
  </dev/null >/dev/null 2>&1 &"
```

The shell server is a normal shell process; it does not write partitions. The
watchdog keeps it alive until the device reboots.

### Experimental builds

Experimental APKs use a separate versionCode (`9001`, `9002`, ... through the
current `9009`) so they can update over each other, but a signed public release
uses a lower versionCode and cannot be installed over an experimental build.
Uninstall the experimental APK before switching to a public release.

## Project structure

Shark-en consists of the Android app, the on-device exploit runner, and optional kernel modules.

```text
Shark-en/
├── app/                         Android app (Gradle project)
│   ├── app/src/main/java/com/shark/kty/
│   │   ├── MainActivity.kt      Four tabs, flow control, manager and Extras state
│   │   ├── UpdateChecker.kt     GitHub update checks
│   │   ├── HistoryStore.kt      Log persistence, history records
│   │   └── DroidspacesModule.kt Droidspaces module download
│   ├── app/src/main/jniLibs/arm64-v8a/
│   │   ├── libk61821.so         6.18.21 runner
│   │   ├── libk61269.so         6.12.69 runner
│   │   ├── libk61238.so         6.12.38 runner
│   │   ├── libk61258.so         6.12.58 runner
│   │   ├── libv2502.so          vivo X300 Pro 6.12.58 runner (embedded LKM payload)
│   │   ├── libv2562.so          vivo X300 Ultra 6.12.58 runner (embedded LKM payload)
│   │   ├── libk66118.so         6.6.118 runner
│   │   ├── libksud_universal.so Dual-KMI universal loader
│   │   ├── libsusfs_guard_lkm.so
│   │   ├── libsusfs_guard_lkm_612.so
│   │   └── libhybridmount.so
│   ├── app/src/main/assets/     manual.md, licenses
│   └── gradle/, keystore/
├── exploit/
│   ├── rust-k61821/             6.18.21 Rust runner
│   ├── rust-kplant/             6.12 / 6.6 Rust runner (feature selects the K source file)
│   ├── payload/                 vivo bundled LKM + symbol table
│   └── src/                     plant_core.inc + K<version>_plant.c (one per kernel)
├── lkm/
│   ├── susfs4ksu-lkm/           SUSFS guard source
│   ├── hybridmount/             VFS provider source
│   └── susfs-tools/             SUSFS rule tools
├── docs/screenshots/            README screenshots
├── ports/coloros-61269/         6.12.69 dual-OTA build notes and recovery tools
├── ports/pkj110-66118/          PKJ110 6.6.118 notes and verification records
├── ports/honor600-66118/        HONOR 600 6.6.118 notes and verification records
├── ports/v2502/                 vivo X300 Pro gate chain notes and LKM details
├── ports/v2562/                 vivo X300 Ultra gate chain notes and LKM details
├── third_party/                 Third-party licenses and materials
├── NOTICE / LICENSE
└── README.md
```

**Module responsibilities**

- `app/`: Kotlin/Compose UI, Shizuku/Stellar calls, exploit chain selection,
  Extras toggles, logging, and online updates.
- `exploit/`: Rust single-entry runner and C plant, responsible for privilege
  escalation, fake cred, `ksud late-load`, and cleanup.
- `lkm/`: Source and build scripts for the SUSFS guard and Hybrid Mount VFS provider.
- `third_party/`: Full third-party license texts and reference materials.

**Tech stack**

- App: Kotlin, Jetpack Compose, COUI-Kit, Shizuku / Stellar API.
- Device side: Rust + C, Android NDK arm64.
- Kernel side: C / GPL-2.0 LKM; the universal KSU KO is in a separate project
  [KSU-Universal](https://github.com/Yunnijian/KSU-Universal).
- Build: Gradle Kotlin DSL, Cargo, Android SDK/NDK, Docker DDK.

## Building from source

App:

```bash
cd app
./gradlew :app:assembleRelease
```

On-device runner (one `libk<version>.so` per kernel, installed into jniLibs automatically):

```bash
export ANDROID_NDK_HOME=/path/to/ndk
./exploit/build-all.sh
```

You can also build a single target:

```bash
cd exploit/rust-kplant
cargo build --release --target aarch64-linux-android \
    --no-default-features --features k66118
```

Available features: `k61269`, `k61238`, `k61258`, `k66118`;
6.18.21 is built separately by `rust-k61821`.

The universal KO and dual-KMI loader are built in
[KSU-Universal](https://github.com/Yunnijian/KSU-Universal); Shark-en only bundles the
compiled `libksud_universal.so`.

## Switching between the upstream and this fork

This fork and the upstream build share the package name (`com.shark.kty`) but use
**different signing keys**, so Android refuses to update one over the other:

```
INSTALL_FAILED_UPDATE_INCOMPATIBLE
```

To switch in either direction:

1. Back up anything you care about.
2. Uninstall the current build.
3. Install the build you want from the matching releases page
   ([this fork](https://github.com/kpgc10kai/Shark-en/releases) or
   [upstream releases](https://github.com/Yunnijian/Shark-Releases)).

Uninstalling clears the app's settings, the selected manager and extras, and the
run history. Root is temporary anyway and disappears on reboot.

The older `com.pyb110.onekey` build is a separate application. It can stay
installed alongside this one, but settings and history are not migrated.

## Notes

- The first Dynamic Switching load requires a clean boot; afterward, switching
  managers does not require a reboot.
- Normal mode requires the corresponding manager APK to be installed first; ksud is
  not bundled with Shark-en.
- KPM is not enabled yet.
- CVE-2026-98260 is a race-condition UAF; any run can cause a kernel panic or reboot.
- The X300 Ultra chain uses CVE-2026-99491, a wacom HID use-after-free; it can
  panic the kernel too. Run it once per boot.
- Use only on your own devices, at your own risk.

## Sources and license

- Shark-en's own code is GPL-3.0; see `LICENSE`. Third-party components are listed in `NOTICE`.
- The universal KSU LKM is based on SukiSU Ultra, GPL-3.0.
- SUSFS guard and Hybrid Mount are GPL-2.0.
- The CVE-2026-98260 design references the public port by AzirX1337 (MIT).
- The X300 Ultra CVE-2026-99491 plant is written from the public CVE
  description and the kernel source; no third-party code is copied into it.
- The UI uses COUI-Kit (MPL-2.0), and remote execution uses the Shizuku API (Apache-2.0).

## Community and feedback

- Telegram: <https://t.me/kpgc10kai>
- GitHub / feedback: <https://github.com/kpgc10kai/Shark-en>

## Release

- This fork: https://github.com/kpgc10kai/Shark-en/releases
- Upstream releases (binaries only, no source):
  https://github.com/Yunnijian/Shark-Releases
- Upstream source repository was removed in November 2026. This fork continues
  from the last synced source (v2.5.1, upstream versionCode 103) and tracks the
  upstream releases page.

### Release policy

- Starting with `2.5.1-en.6`, published APKs are **retained as release assets**.
  Older superseded or intermediate builds may still be archived.
- Superseded, broken or intermediate builds keep a notice page as a
  **pre-release** with the APK removed, so their old links still lead to
  https://github.com/kpgc10kai/Shark-en/releases/latest
- `tools/archive-release.sh` refuses to archive retained tags from `2.5.1-en.6` onward.
- Archiving is scripted: `tools/archive-release.sh v2.5.1-en.2` removes the
  assets, marks the release as a pre-release, and leaves the latest-download
  notice.

### Update history

| Fork release | Upstream | Changes |
|---|---|---|
| `2.4.1-en.1` | 2.4 | Auto root on boot (English UI) |
| `2.4.1-en.2` | 2.4.1 | Device table entry for Xiaomi 18 Pro |
| `2.4.1-en.3` | 2.4.1 | `libk61821.so` rebuilt with the Xiaomi 18 Pro `6.18.21-g1d099` profile (offsets verified offline against the firmware) |
| `2.5-en.1` | 2.5 | Xiaomi 18 Fold / Pad 9 Pro Max `6.18.21-g805aa6adea19` profile added (**experimental**; values copied from upstream, not yet verified against the matching firmware) |
| `2.5-en.2` | 2.5 | **Wireless ADB pairing** (experimental): pair from Settings, auto-grant `WRITE_SECURE_SETTINGS`, then run the root flow over the paired loopback ADB connection — no PC or separate Stellar/Shizuku app |
| `2.5-en.3` | 2.5 | Wireless ADB polish: opens Developer options scrolled to/highlighting “Wireless debugging”, keeps discovery running until the pairing dialog appears, and returns to the app via `am start` after pairing |
| `2.5-en.4` | 2.5 | Home action split like upstream: left “Wireless debugging” button (activate/pair) and right root button |
| `2.5-en.5` | 2.5 | Shortened the left button to “Wireless ADB” and gave both buttons the same accent color |
| `2.5-en.6` | 2.5 | Equal 50:50 button widths and single-line labels |
| `2.5-en.7` | 2.5 | Status card follows the active backend (`Wireless ADB authorized` / `not authorized`) instead of a fixed Stellar label |
| `2.5-en.8` | 2.5 | Fixed the wireless backend: one ADB connection per command, so the exploit no longer exits immediately with `-1`; translated the ported ADB log/error strings to English |
| `2.5-en.9` | 2.5 | Stream the exploit output into the log live; restore ftrace (`tracing_on=0`, `buffer_size_kb=1`) after a successful run; document the `EXIT=13` system-trace workaround |
| `2.5-en.10` | 2.5 | ftrace restore no longer blocks the flow on a manager root prompt (3 s timeout) |
| `2.5-en.11` | 2.5 | Stop reading as soon as the exploit exit marker arrives and add a 180 s watchdog, so a failed plant that parks a holder cannot hang the app |
| `2.5-en.12` | 2.5 | Manual: retry/reboot guidance for `FAIL=fake-cred` and repeated `EXIT=13` failures |
| `2.5-en.13` | 2.5 | Wireless backend now passes the environment and working directory, fixing `env missing ksud` on vivo/iQOO late-load |
| `2.5-en.14` | 2.5 | Manual: `FAIL=selinux` retry-versus-reboot guidance |
| `2.5.1-en.1` | 2.5.1 | Aligned with upstream 2.5.1: removed all vivo/iQOO support; added Xiaomi Xuanjie O1 (Pad 7S Pro) and O3 (Pad 9 Pro Max) 6.18.21 profiles |
| `2.5.1-en.2` | 2.5.1 | Fixed update checker: `2.5-en.14` no longer compares as newer than `2.5.1`, so the update dialog appears again |
| `2.5.1-en.3` | 2.5.1 | Issue #6: 6.6.118 KASLR low-21 alignment fix; automatic wireless pairing via the accessibility helper; paired-notification cleanup; supervisor timeout; manual/README updates |
| `2.5.1-en.4` | 2.5.1 | Wired ADB activation (`tools/wired-adb.sh`); pairing-helper status in Extras; bounded pairing timeouts; digest-first update checks; supervisor notification cleanup; `probe`/`--help` and no-arg diagnostics; archive tooling |
| `2.5.1-en.5` | 2.5.1 | SukiSU Nova manager support; robust pairing-code auto entry; KASLR single-scan fast path for aligned kernels; soft-reboot troubleshooting guidance |
| `2.5.1-en.6` | 2.5.1 | YukiSU manager support (`org.rouyashiki.yukisu`); seven manager choices; YukiSU late-load and universal-switch integration |
| `2.5.1-en.7` | 2.5.1 | HONOR 600 (VKJ-NX9) 6.6.118 profile, verified on-device; `experimental/shellserver` features promoted (YukiSU, SukiSU Nova, wireless ADB); README cleanup and line-ending normalization |
| `2.5.1-en.8` | 2.5.1 | Xiaomi 18 Pro Max (`madrid`) `6.18.21-g73d8f0bd19e0` profile, verified end to end on-device; `sizeof(task_struct)` is now a per-profile `task_bytes` (5760 here, 5248 on the OnePlus builds) |
| `2.5.2` | 2.5.2 | Renamed the fork to **Shark-en**; OnePlus 12 (CPH2573) `6.1.157` chain added; Telegram community link; GitHub feedback page; donation links removed |

Each release stamps its own `2.5-en.N` version and is signed with the fork's
release key. Every release ships the signed APK together with its SHA-256 file.

### Planned / not yet ported

- **Pairing UI polish / English strings** — the current pairing flow uses the
  notification-based code entry inherited from Stellar; dedicated in-app screens
  and translations are still pending.
- **Device testing** — wireless ADB activation is experimental; verify on the
  target OnePlus devices before relying on it.
- Upstream Xiaomi 18 Fold profile remains experimental (see `2.5-en.1`).

Universal kernel release:

- https://github.com/Yunnijian/KSU-Universal/releases/tag/v1.1.0
- `ksu_universal-android16-6.12.ko`
- `ksu_universal-android17-6.18.ko`
- `ksud_universal`























