# Nivqo

[繁體中文](README.md) | **English**

Nivqo is an independent third-party open-source project focused on Facebook / Messenger localization and feature integration. It is based on Morphe Manager, HushFacebook, and HushMessenger, with Traditional Chinese support, Facebook / Messenger integration, and HushMessenger settings embedded directly inside Messenger.

The main reason this project exists is that the upstream projects currently do not provide complete Chinese language support. Nivqo therefore adds a Traditional Chinese interface and related usability adjustments so Chinese-speaking users can more easily use the Facebook / Messenger plugin features.

Nivqo is not intended to replace the upstream projects. Its purpose is to fill the current gap for Chinese-speaking users. **If the upstream projects later provide official Chinese plugin support and HushMessenger settings/features are officially integrated directly into Messenger, this project will be discontinued and removed.**

> Nivqo is not an official product of Meta, Facebook, Messenger, Morphe, or SysAdminDoc. Those names are used only to describe compatibility and upstream sources.

## Add Nivqo to the original Morphe Manager

If you use the **original Morphe Manager**, you do not need Nivqo Manager and you do not need to add separate Facebook and Messenger source URLs.

1. Open **Patch sources** in Morphe Manager.
2. Tap the **+** button to add a remote source.
3. Paste this single repository URL:

   `https://github.com/SkillGodAk/Nivqo`

4. Add the source. Morphe reads the repository's root `patches-bundle.json` and installs **Nivqo Patches** (current stable source version: `1.7.0`).
5. The single source contains all 132 HushFacebook patches and 145 HushMessenger patches, for 277 patches total. Future combined MPP updates are delivered through the same source.

The original Morphe Manager does not include Nivqo Manager's Traditional Chinese patch-metadata localization, so some patch names/descriptions inside Morphe may remain in English. The actual Nivqo HushFacebook / HushMessenger cores are still used, so their in-app plugin settings keep the Traditional Chinese interface and language options.

> Do not enable both **Nivqo Patches** and the separate HushFacebook / HushMessenger sources at the same time, or the same patches will appear from multiple sources.

## Highlights

### Facebook

- Traditional Chinese / English HushFacebook interface
- Facebook video, Reels, and Stories download features
- Controls for sponsored, suggested, and other distracting content
- Feed, notification, playback, appearance, and download options
- HushFacebook settings integrated into Facebook settings
- Facebook / Messenger redirect control
- Keeps the original HushFacebook feature set while following compatible builds

### Messenger

- Traditional Chinese / English HushMessenger interface
- HushMessenger settings embedded directly inside Messenger
- Long-press the Messenger logo at the upper-left of the Messenger home screen to open settings
- Controls for selected recommendations, ads, and other distracting content
- Messenger personalization and chat-related controls
- Can be used together with the matching patched Facebook build

## Important: the exact build number matters

**Check the APK `versionCode`. The visible Facebook / Messenger version name is not enough.**

Meta may publish multiple different builds under the same version name. Their DEX / resource layouts can differ, so a different `versionCode` may result in:

- patch failure
- patch targets not found
- missing or broken features
- crashes or unexpected behavior after installation

Use one of the supported builds below.

### Facebook

| Version name | Supported versionCode | Architecture / notes |
| --- | ---: | --- |
| 589.0.0.103.55 | `707827137` | arm64-v8a (Android 11+) |
| 589.0.0.103.55 | `707827136` | armeabi-v7a (Android 11+) |

### Messenger

| Version name | Supported versionCode | Architecture |
| --- | --- | --- |
| 588.1.0.66.98 | `347617499` / `347617503` / `347617515` / `347617516` / `347617517` / `347617519` / `347617532` / `347617533` / `347617535` / `347617537` / `347617569` / `347617572` / `347617586` / `347617587` / `347617588` / `347617590` | arm64-v8a |
| 588.1.0.66.98 | `347617497` / `347617513` / `347617566` / `347617583` | armeabi-v7a |

> **The same versionName does not guarantee compatibility. Use the versionCode as the deciding value.**  
> If Manager reports an unsupported build, verify that the original APK matches one of the exact build codes above.

## Usage

1. Install Nivqo Manager.
2. Prepare an original Facebook or Messenger APK whose `versionCode` exactly matches a supported build above.
3. Select Facebook / Messenger and the patches you want in Manager.
4. Your own APK signing key is created when you begin patching.
5. Future updates to the same patched app must continue using the same signing key.

### Signing key

Each user should sign patched APKs with their own Manager key.

- Nivqo does **not** ship with the author's private patch signing key.
- Export and back up your signing key before reinstalling Manager or clearing its data.
- If the original key is lost, newly signed APKs generally cannot update the old patched installation in place.

## Update model

Starting with Nivqo v1.32.0, updates are split into two layers:

Current core channels:

- Nivqo Patches `1.7.0` (combined: Facebook 132 + Messenger 145 = 277 patches)
- Nivqo Manager `2.10.2` (Morphe Manager 2.10.2 / Patcher 2.8.2)
- HushFacebook `0.27.0-nivqo.1` (132 patches for Facebook 589.0.0.103.55)
- HushMessenger `0.32.0-nivqo.1` (145 patches for Messenger 588.1.0.66.98)
- Manager includes Traditional Chinese patch names/descriptions for both current cores.

- **HushFacebook / HushMessenger patch cores** are served by Nivqo's own GitHub update channel. By default Nivqo syncs only formally published upstream Releases/Tags; `main`, unreleased commits and prereleases are not adopted unless explicitly chosen. Formal releases are merged with Nivqo's Traditional Chinese/custom changes and tested before publication.
- **Nivqo Manager itself** is released only when Manager code changes, and future Manager updates are resolved from `SkillGodAk/Nivqo` GitHub Releases.

The Manager APK still contains fallback HushFacebook / HushMessenger bundles for offline or first-run use. **Those bundled copies are used only when no local bundle exists and never overwrite a core that has already been updated from GitHub.**

## Releases

GitHub Releases contain **only the official Nivqo Manager APK**.

This repository does not redistribute complete Facebook or Messenger APKs. Obtain the original app build yourself and make sure its `versionCode` matches the supported list before patching it with Nivqo.

To use official Morphe patches in Nivqo, open **Sources → + → Remote** and enter `https://github.com/MorpheApp/morphe-patches`. Startup and background updates still use Nivqo channels.

Current Manager:

- App: Nivqo
- Package: `app.nivqo.manager`
- Manager base version: `2.10.2`

## Source code

Main source trees:

- `source/morphe-manager` — Nivqo Manager / Morphe Manager derivative
- `source/hushfacebook` — Facebook patches and localization
- `source/hushmessenger` — Messenger patches, localization, and embedded settings entry
- `source/morphe-patcher`
- `source/morphe-patches-gradle-plugin`
- `source/morphe-library`
- `source/jadb`


## Upstream projects and thanks

Special thanks to **SysAdminDoc**:

- [SysAdminDoc](https://github.com/SysAdminDoc)
- [HushFacebook](https://github.com/SysAdminDoc/HushFacebook)
- [HushMessenger](https://github.com/SysAdminDoc/HushMessenger)

Thanks also to the Morphe project:

- [Morphe Manager](https://github.com/MorpheApp/morphe-manager)
- [Morphe organization](https://github.com/MorpheApp)

Nivqo modifications do not imply official support or endorsement from any upstream author. Original LICENSE / NOTICE files are preserved in their respective source trees.

See [SOURCES.md](docs/SOURCES.md) for more detail.

## License

Nivqo's GPL-derived modifications are provided under the applicable GPLv3 terms. Third-party components retain their own original licenses. See the `LICENSE` / `NOTICE` files in each source directory.

Nivqo is an independent third-party project and is not officially affiliated with Meta, Facebook, Messenger, Morphe, or SysAdminDoc. See [`docs/LEGAL.md`](docs/LEGAL.md) for licensing, branding, and Taiwan-specific legal risk notes.