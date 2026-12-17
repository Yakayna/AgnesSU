#!/usr/bin/env bash
# Build the Shark exploit runners that AgnesSU ships in its manager APK.
#
# Vendored from kpgc10kai/Shark-en (GPL-3.0, see ../LICENSE and ../NOTICE).
# The only source changes are in the two Rust runners: they know the AgnesSU
# manager package (com.agnessu.yakayn) and treat it like its BakaSU parent for
# module parameters, crown handling and allow_shell.
#
# Usage: ANDROID_NDK_HOME=/path/to/ndk bash shark/build_runners.sh
#   SHARK_OUT     override output dir (default manager/app/src/main/jniLibs/arm64-v8a)
#   SHARK_CARGO   rustup toolchain selector, e.g. "+1.98.1" (empty = default)
set -euo pipefail

ROOT=$(cd "$(dirname "$0")/.." && pwd)
OUT=${SHARK_OUT:-$ROOT/manager/app/src/main/jniLibs/arm64-v8a}
NDK=${ANDROID_NDK_HOME:-}
CARGO=${SHARK_CARGO:-}
TARGET=aarch64-linux-android

if [ -z "$NDK" ] || [ ! -d "$NDK" ]; then
    echo "ANDROID_NDK_HOME must point at an installed NDK" >&2
    exit 1
fi
case "$(uname -s)" in
    Darwin) HOST_TAG=darwin-x86_64 ;;
    *) HOST_TAG=linux-x86_64 ;;
esac
LINKER="$NDK/toolchains/llvm/prebuilt/$HOST_TAG/bin/aarch64-linux-android31-clang"
export CARGO_TARGET_AARCH64_LINUX_ANDROID_LINKER="$LINKER"
export ANDROID_NDK_HOME="$NDK"
mkdir -p "$OUT"

# Non-vivo CVE-2026-98260 chains. Each feature selects its own C plant; the
# resulting binary is executed from the manager's nativeLibraryDir.
cd "$ROOT/shark/exploit/rust-kplant"
for f in k61269 k61238 k61258 k66118; do
    CARGO_TARGET_DIR="target/$f" cargo $CARGO build --release --target "$TARGET" \
        --no-default-features --features "$f"
    cp "target/$f/$TARGET/release/kplant" "$OUT/lib$f.so"
done

# CVE-2026-98260 6.18.21 family: one crate, per-port C plant selected at build
# time through PLANT_SRC.
cd ../rust-k61821
build_k61821() {
    local name="$1" src="$2"
    CARGO_TARGET_DIR="target/$name" PLANT_SRC="$src" cargo $CARGO build --release --target "$TARGET"
    cp "target/$name/$TARGET/release/k61821" "$OUT/$name"
}
build_k61821 libk61821.so ../src/K61821_plant.c
build_k61821 libk61821p.so ../src/K61821P_plant.c
build_k61821 libk61821p553.so ../src/K61821P553_plant.c
build_k61821 libk61821g805.so ../src/K61821G805_plant.c
build_k61821 libk61821g805b.so ../src/K61821G805B_plant.c

chmod 755 "$OUT"/libk6*.so
echo "built $(ls "$OUT"/libk6*.so | wc -l) runners into $OUT"
