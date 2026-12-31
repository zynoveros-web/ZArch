# ZArch — ZArchiver X by OverStudio

A modern Android file manager and archive utility built with Kotlin, Jetpack Compose and the [Miuix UI library](https://github.com/compose-miuix-ui/miuix).

> **Development status:** early development. This repository is a clean-room implementation, not a modified or repackaged copy of ZArchiver.

## Goals

- Miuix-inspired native Android interface
- Storage Access Framework file browsing
- ZIP archive creation and extraction
- Password-protected ZIP support
- File operations: copy, move, rename and delete
- Expand archive support after licensing and compatibility review
- Automated Android builds with GitHub Actions

## Current status

| Feature | Status |
|---|---|
| Android project scaffold | In progress |
| Miuix UI integration | In progress |
| Storage folder picker | Planned / scaffold |
| ZIP extraction | Planned / not device-verified |
| ZIP creation | Planned |
| RAR / 7z | Planned |
| Signed release APK | Not available yet |

No installable APK is published in this initial commit. CI is intended to produce a debug APK artifact after the project builds successfully.

## Build

Open this repository in Android Studio, allow Gradle sync, then run the `app` configuration. See [BUILDING.md](BUILDING.md).

## Project identity

- App name: **ZArchiver X**
- Repository: **ZArch**
- Package: `studio.over.zarchiverx`
- Publisher: **OverStudio**
- Current version: `0.1.0-dev`

## License

Project code: MIT. Third-party dependencies retain their own licenses; see [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md).
