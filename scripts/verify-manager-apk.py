#!/usr/bin/env python3
"""Fail-closed Nivqo release APK check: bundled patcher version and offline cores.

This intentionally examines the actual APK bytes (including the shrunk JVM host)
rather than trusting Gradle dependency declarations.
"""
import argparse
import io
import lzma
import re
import sys
import zipfile
from hashlib import sha256
from pathlib import Path


def version_properties(z: zipfile.ZipFile) -> str:
    item = "app/morphe/patcher/version.properties"
    contents = z.read(item).decode("utf-8")
    match = re.fullmatch(r"version=([0-9]+\.[0-9]+\.[0-9]+)\s*", contents)
    if not match:
        raise ValueError(f"Invalid bundled {item}: {contents!r}")
    return match.group(1)


def main() -> int:
    parser = argparse.ArgumentParser()
    parser.add_argument("apk", type=Path)
    parser.add_argument("--patcher-version", required=True)
    parser.add_argument("--facebook-version", default="0.26.0")
    parser.add_argument("--messenger-version", default="0.32.0")
    args = parser.parse_args()
    expected = args.patcher_version
    if not re.fullmatch(r"\d+\.\d+\.\d+", expected):
        raise ValueError(f"Bad expected patcher version: {expected}")
    with zipfile.ZipFile(args.apk) as z:
        android = version_properties(z)
        with zipfile.ZipFile(io.BytesIO(lzma.decompress(z.read("assets/jvm/patcher-host.jar.xz")))) as host:
            jvm = version_properties(host)
        if android != expected or jvm != expected:
            raise ValueError(f"Wrong embedded Patcher: Android={android}, Host={jvm}, expected={expected}")
        print(f"Verified APK Android + JVM Patcher: {expected}")
        names = set(z.namelist())
        for core, version in [("hushfacebook", args.facebook_version), ("hushmessenger", args.messenger_version)]:
            asset = f"assets/morphe-hush/{core}-{version}.mpp"
            data = z.read(asset)
            local = Path(f"source/morphe-manager/app/src/main/assets/morphe-hush/{core}-{version}.mpp")
            if sha256(data).digest() != sha256(local.read_bytes()).digest():
                raise ValueError(f"Offline core hash mismatch: {asset}")
            with zipfile.ZipFile(io.BytesIO(data)) as corezip:
                import email
                manifest = email.message_from_bytes(corezip.read("META-INF/MANIFEST.MF"))
                required = manifest.get("Patcher-Version")
                if required is not None and tuple(map(int, required.split("."))) > tuple(map(int, expected.split("."))):
                    raise ValueError(f"{core} requires Patcher {required} > bundled {expected}")
                print(f"Verified {core} {version}: requires Patcher {required}; SHA256 {sha256(data).hexdigest().upper()}")
        old = ("hushfacebook-0.25.0.mpp", "hushmessenger-0.31.0.mpp")
        if any(any(x in name for name in names) for x in old):
            raise ValueError("Obsolete offline core remains in release APK")
    print(f"Verified APK SHA256: {sha256(args.apk.read_bytes()).hexdigest().upper()}")
    return 0


if __name__ == "__main__":
    try:
        sys.exit(main())
    except Exception as exc:
        print(f"RELEASE VERIFICATION FAILED: {exc}", file=sys.stderr)
        sys.exit(1)
