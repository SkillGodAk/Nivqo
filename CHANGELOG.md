## 1.7.0 (2026-12-11)

* **Manager:** 同步 Morphe Manager 2.10.2 與 Patcher 2.8.2。手動加入的 Morphe 官方來源會在重開後保留。全新安裝預載 Nivqo 自家來源，啟動與背景更新沿用 Nivqo 通道。
* **Facebook:** 更新至 HushFacebook 0.27.0，共 132 項修補，適用 Facebook 589.0.0.103.55。更新動態消息返回行為、頂部列外觀、Reels 顯示和 Marketplace 進階篩選。
* **Messenger:** 沿用 HushMessenger 0.32.0 的 145 項修補，適用 Messenger 588.1.0.66.98。
* **Nivqo:** 合併 277 項修補，保留繁中、原 APK 與修補包簽章。

* **Manager:** Integrates Morphe Manager 2.10.2 and Patcher 2.8.2. The manually added official Morphe source survives a restart. Startup and background update checks use Nivqo channels.
* **Facebook:** Updates HushFacebook to 0.27.0 (132 patches for stock Facebook 589.0.0.103.55), with refinements to feed navigation, top bar appearance, Reels and Marketplace filters.
* **Messenger:** Keeps HushMessenger 0.32.0 (145 patches for stock Messenger 588.1.0.66.98).

## 1.6.0 (2026-12-01)

* **Manager:** Nivqo Manager 2.9.0 / Morphe Patcher 2.7.0, with Nivqo-only update notifications, original APK signing identity, Traditional Chinese localization and existing Messenger-button routing preserved.
* **Facebook:** HushFacebook 0.26.0, 132 patches for stock Facebook 588.0.0.42.55. Includes profile/Page search, hiding older feed posts and suggested Groups, app-icon selection, story seek-bar refinements and Reels layout fixes.
* **Messenger:** HushMessenger 0.32.0, 145 patches for stock Messenger 588.1.0.66.98. Adds scheduling and chat organization/privacy controls; preserves Nivqo locale and original bundle signing.
* **Nivqo:** Combined 277 patches (132 Facebook + 145 Messenger), three Ed25519-signed MPPs, and updated offline cores bundled in Manager. The intermittent Facebook screen flash is not yet confirmed fixed.

* **English:** Nivqo Manager 2.9.0 / Patcher 2.7.0; HushFacebook 0.26.0 (132 patches) and HushMessenger 0.32.0 (145 patches), combined as Nivqo Patches 1.6.0 (277 patches). Preserves Nivqo-only OTA, Traditional Chinese, Messenger-button routing, and existing signing identities.

## 1.5.0 (2026-11-27)

* **Manager:** Nivqo Manager 2.8.0、Morphe Patcher 2.6.0。新增修補進度與批次操作資訊、下載中斷等待網路後恢復、Android 15 以上啟動效能改善。僅保留 Nivqo 自家更新來源，不套用 Morphe API 更新備援。
* **Facebook:** HushFacebook 0.25.0（128 項），支援原版 Facebook 588.0.0.42.55；聊天室背景、社團貼文過濾、長影片側邊按鈕及多項 Reels 修正。
* **Messenger:** HushMessenger 0.31.0（129 項），支援相容原版 Messenger 588.1.0.66.98；Instants 分頁、置頂訊息、自訂音效、離線顯示及安靜模式。
* **Nivqo:** 合併 257 個補丁，保留繁中、Nivqo 獨立 OTA、Messenger 頂部路由、相同 Ed25519 簽署身分與離線補丁核心。

* **Manager:** Nivqo Manager 2.8.0 with Patcher 2.6.0; enhanced patch/batch information, network-aware download resume and faster startup on Android 15+. Only Nivqo-managed self-update channels; Morphe API manager-update fallback excluded.
* **Facebook:** HushFacebook 0.25.0, 128 patches for stock Facebook 588.0.0.42.55; chat backgrounds, group post filtering, long-video controls and Reels fixes.
* **Messenger:** HushMessenger 0.31.0, 129 patches for compatible stock Messenger 588.1.0.66.98; Instants, pinned messages, custom sounds, appear-offline and Quiet mode.
* **Nivqo:** 257 combined patches; Traditional Chinese, Nivqo-only OTA, Messenger routing, original Ed25519 signing identity and offline bundle seeds preserved.

## 1.4.0 (2026-11-25)

* **Manager:** Manager 2.7.1 修正修補時無法開啟包含中文等非 ASCII 字元的檔案路徑。Patcher 2.5.0 和 HushMessenger 0.30.0（98 個補丁）保持不變。
* **Facebook:** HushFacebook 0.24.0（127 個補丁），支援 Facebook 588.0.0.42.55，新增影片緩衝大小、背景播放下一部 Reels、留言自動翻譯、App 內代理、限時動態控制與平板版面改進；修正 Android 9／10 相容性。
* **Messenger:** 0.30.0（98 個補丁），本次維持不變。
* **Nivqo:** 保留 Nivqo 原簽章、繁中設定、獨立更新來源、Messenger 頂部按鈕及離線核心；合併補丁 1.4.0 共 225 項。

* **Manager:** Manager 2.7.1 fixes opening files with non-ASCII paths during patching. Patcher 2.5.0 and HushMessenger 0.30.0 (98 patches) remain unchanged.
* **Facebook:** HushFacebook 0.24.0 (127 patches) for stock Facebook 588.0.0.42.55; video buffer, next background reel, automatic comment translation, in-app proxy, Stories controls and tablet fixes; Android 9/10 compatibility improvements.
* **Messenger:** 0.30.0 (98 patches), unchanged.
* **Nivqo:** 225 combined patches, original signing, Nivqo-only updates, Traditional Chinese localization and offline bundles preserved.

## 1.3.0 (2026-11-22)

### 新增與改善

* **Manager:** 更新至 Morphe Manager 2.7.0、Patcher 2.5.0，新增補丁選項搜尋與介面改進，改善大型檔案下載、複製 APK 識別及修補效能。
* **Facebook:** HushFacebook 0.23.0，**126 個補丁**，適用 Facebook 587.0.0.39.55。加入摺疊長文、影片背景播放、隱藏 Repost 等功能，保留 Nivqo 頂部 Messenger 按鈕與繁中設定。
* **Messenger:** HushMessenger 0.30.0，**98 個補丁**，適用 Messenger 587.0.0.54.96 相容原版；新增通話字幕、聊天預覽與選單管理、限時動態分頁控制和相簿 Instant。
* **Nivqo:** 合併 **Nivqo Patches 1.3.0**，Facebook 126＋Messenger 98，共 **224 個補丁**。保留原簽章、繁中／英文／跟隨系統、原獨立自動更新通道、離線核心，以及排除 Morphe 舊來源／上游更新通知的安全機制。
* **注意：** 升級 Manager 不會替已安裝的 Facebook／Messenger 自動套用新補丁；須先取得上述相容原版 APK，再重新修補及安裝。

### English

* **Manager:** Upgrades Morphe Manager to 2.7.0 and Patcher to 2.5.0 with patch-option search, improved downloads, clone identification and performance.
* **Facebook:** HushFacebook 0.23.0 includes 126 patches for stock Facebook 587.0.0.39.55, adding folded text, background video and Repost controls.
* **Messenger:** HushMessenger 0.30.0 includes 98 patches for compatible stock Messenger 587.0.0.54.96, including live call captions, menu and Stories controls, and gallery Instants.
* **Nivqo:** Nivqo Patches 1.3.0 combines 224 patches while preserving the Nivqo-branded Manager, locales, signed bundles, offline seeds and its own OTA channel. Repatch matching original APKs for new functionality.

## 1.2.0 (2026-11-08)

### 新增與改善

* **Manager：** 更新至 Morphe Manager 2.5.0、Morphe Patcher 2.3.0，改善修補進度、安裝選項、已下載 APK 的排序、修補設定及穩定性。
* **Facebook：** 更新 HushFacebook 0.21.0，提供 **117 個補丁**，適用 Facebook 585.0.0.47.54；新增照片輪播、外語貼文翻譯、限時動態播放控制與清爽畫面、搜尋貼文分頁，並修正部分留言與返回列表問題。
* **Messenger：** 更新 HushMessenger 0.29.0，提供 **88 個補丁**，適用 Messenger 586.0.0.55.92 指定相容 APK；新增撥號前確認、通話錄音、指定聊天隱藏、已儲存訊息搜尋、自訂訊息選單及聊天主題等功能。
* **Nivqo：** 更新 **Nivqo Patches 1.2.0**，整合 Facebook 117＋Messenger 88，共 **205 個補丁**。保留 Nivqo Logo、繁體中文／英文／跟隨系統、Facebook 頂部 Messenger 按鈕、離線核心、Nivqo 獨立數位簽章和自動更新。
* **注意：** 更新 Manager 不會自動修改已安裝的 Facebook 或 Messenger；要使用新版補丁，必須以相容的原版 APK 重新修補。

### English

* **Manager:** Morphe Manager 2.5.0 and Patcher 2.3.0 improve patch progress, installation, APK sorting, and patch option handling.
* **Facebook:** HushFacebook 0.21.0 with 117 patches for Facebook 585.0.0.47.54.
* **Messenger:** HushMessenger 0.29.0 with 88 patches for compatible Messenger 586.0.0.55.92 builds.
* **Nivqo:** Nivqo Patches 1.2.0 combines 205 patches with Traditional Chinese descriptions, signed bundles, offline cores and the Nivqo-branded UI. Repatch compatible original APKs to apply changes.

## 1.1.0 (2026-11-03)

### New Features

* **Manager:** 繁體中文：更新至正式 Morphe Manager 2.3.0、Morphe Patcher 2.1.0，新增補丁簽章驗證與來源金鑰固定，保留 Nivqo 繁中、English、跟隨系統、離線核心與原有更新通道。
* **Facebook:** 繁體中文：升級 HushFacebook 0.20.0（109 個補丁），適用 Facebook 585.0.0.47.54。新增限時動態圓形縮圖、Reels 影片日期、直播回放播放速度、首頁返回時保留位置、留言與搜尋介面選項。
* **Messenger:** 繁體中文：升級 HushMessenger 0.28.0（71 個補丁、63 個功能控制項），適用 Messenger 585.0.0.53.94 相容的 7 個 ARM64／ARMv7 建置。新增語音訊息儲存、相簿選取直接加入聊天室、指定聯絡人的安靜來電、Material You 自訂顏色、可選的 GmsCore 支援。
* **General:** 繁體中文：Nivqo Patches 1.1.0 合併 Facebook 109＋Messenger 71，共 180 個補丁；Nivqo 自行建置的補丁使用獨立 Ed25519 簽章。舊版已修補的 App 必須用相容原版 APK 重新修補。
* **Manager:** English: Updates to formal Morphe Manager 2.3.0 and Morphe Patcher 2.1.0, adding patch-bundle signature verification and signing-key pinning while retaining Nivqo language options, offline cores and update sources.
* **Facebook:** English: Formal HushFacebook 0.20.0 (109 patches) for Facebook 585.0.0.47.54 with round Stories, reel dates, live replay speed, keep-Home-position, comments and search controls.
* **Messenger:** English: Formal HushMessenger 0.28.0 (71 patches, 63 controls) for compatible Messenger 585.0.0.53.94 ARM64/ARMv7 builds; save voice recordings, direct gallery picks, selective quiet calls, custom Material You colors and optional GmsCore.
* **General:** English: Nivqo Patches 1.1.0 combines 180 patches. Custom Nivqo bundles are signed with Nivqo's own Ed25519 key. Repatch compatible original Facebook and Messenger APKs to apply the new cores.

## 1.0.0 (2026-10-28)

### New Features

* **Facebook:** 繁體中文：更新至正式 HushFacebook 0.19.0（105 個補丁），支援 Facebook 584.0.0.51.56。新增貼文按鈕自訂、Reels 雙擊快轉、留言手勢、影片預設靜音、首頁標題與徽章顏色等功能。
* **Messenger:** 繁體中文：更新至正式 HushMessenger 0.27.0（66 個補丁、59 個控制項），支援 Messenger 584.1.0.61.98 的相容原版 APK。新增來電安靜通知、手動標記已讀、方形頭像與相簿選取等功能。
* **General:** 繁體中文：Nivqo Patches 1.0.0 合併 Facebook 105＋Messenger 66，共 171 個補丁。更新 Morphe Patcher 2.0.1 並準備 Manager 2.2.0，保留 Nivqo 繁體中文、English、跟隨系統、Messenger 按鈕及離線雙核心。
* **Facebook:** English: Syncs formal HushFacebook 0.19.0 (105 patches), targeting Facebook 584.0.0.51.56. Adds customizable post buttons, double-tap video skipping, comment gestures, muted feed videos and home header colors.
* **Messenger:** English: Syncs formal HushMessenger 0.27.0 (66 patches and 59 controls), targeting compatible original Messenger 584.1.0.61.98 APKs, with quiet incoming calls, a mark-as-read button, square avatars and gallery selection.
* **General:** English: Nivqo Patches 1.0.0 combines 171 patches on Morphe Patcher 2.0.1. Preserves Nivqo language options, Messenger button routing and bundled offline cores; prepares Manager 2.2.0.

## 0.9.0 (2026-10-17)

### New Features

* **Facebook:** 繁體中文：同步正式 HushFacebook 0.14.0，擴充為 91 個 Patch，支援 Facebook 583.0.0.39.55。新增略過無聲片段、HD 限時動態上傳、頂部分頁列、保留原始音訊及改善子母畫面、進度條和深色模式。保留 Nivqo 繁中設定及 Messenger 按鈕行為。
* **Messenger:** 繁體中文：維持正式 HushMessenger 0.24.0，57 個 Patch、51 個控制項。**僅支援 Messenger 583.0.0.29.95 的六個 arm64 build，582 已不支援。**
* **General:** 繁體中文：Nivqo Patches 0.9.0 整合 Facebook 91＋Messenger 57，共 148 個 Patch；Manager 維持正式 1.35.0，Patcher 維持正式 1.15.1，不採用開發版。
* **Facebook:** English: Syncs formal HushFacebook 0.14.0 (91 patches), targeting Facebook 583.0.0.39.55, with silent-part skipping, HD Story uploads, top tab bar, original audio and playback/theme fixes, preserving Nivqo localization and Messenger button routing.
* **Messenger:** English: Retains formal HushMessenger 0.24.0 (57 patches, 51 controls), supporting only six arm64 builds of Messenger 583.0.0.29.95, not 582.
* **General:** English: Nivqo Patches 0.9.0 combines 148 patches (Facebook 91 + Messenger 57), preserving formal Manager 1.35.0 and Patcher 1.15.1.

## 0.8.0 (2026-10-16)

### New Features

* **Facebook:** 繁體中文：同步正式 HushFacebook 0.13.0，保留 88 個 Patch。新增隱藏轉發貼文、聊天 Meta AI 按鈕、靜默儲存及音樂限時動態相片下載，修正 Reels 進度條、子母畫面與下載問題；保留 Nivqo 繁中及 Messenger 按鈕行為。
* **Messenger:** 繁體中文：同步正式 HushMessenger 0.24.0，57 個 Patch、51 個控制項。新增最多釘選 20 個聊天室、粗體／斜體、隱藏分頁與背景掃描控制，保留繁中設定。**只支援 Messenger 583.0.0.29.95（六個 arm64 build），不再支援 582。**
* **General:** 繁體中文：Nivqo Patches 0.8.0 整合 Facebook 88＋Messenger 57，共 145 個 Patch；Nivqo Manager 維持正式 1.35.0，Morphe Patcher 維持正式 1.15.1，保留自動更新與繁體中文說明。
* **Facebook:** English: Syncs formal HushFacebook 0.13.0 with 88 patches, repost filtering, Meta AI chat controls, quiet saves, music-Story photo saving, and Reels/download fixes. Retains Nivqo Traditional Chinese and Messenger button routing.
* **Messenger:** English: Syncs formal HushMessenger 0.24.0 with 57 patches and 51 controls, pinned chats, bold/italic text, tab hiding, background-scan controls, and Traditional Chinese settings. **Messenger 583.0.0.29.95, six arm64 builds only; Messenger 582 is no longer supported.**
* **General:** English: Nivqo Patches 0.8.0 combines 145 patches (Facebook 88 + Messenger 57), preserving Manager 1.35.0, Patcher 1.15.1, automatic updates and localization.

## 0.7.0 (2026-10-14)

### New Features

* **Facebook:** 繁體中文：更新至正式 HushFacebook 0.12.0-nivqo.1，共 88 個 Patch；加入逐格播放、Reels 進度條與跳轉、導覽列固定和 Messenger 通知控制。補足 89 條新的繁中設定文字，保留 Nivqo 雙向 Messenger 按鈕及既有設定；Manager 繁中 Patch 說明涵蓋 88／88。
* **Messenger:** 繁體中文：更新至正式 HushMessenger 0.23.0-nivqo.1，共 50 個 Patch、44 個控制項識別鍵；新增自動回覆、字型、消失訊息上滑防誤觸、廣告追蹤控制與音訊相容性修正。新增 48 條設定繁中譯文及 7 個新控制項譯文；**僅相容 Messenger 582.0.0.61.92**，已移除 580／581。
* **General:** 繁體中文：Nivqo Patches 0.7.0 整合 Facebook 88 ＋ Messenger 50，共 138 個 Patch，保留跨核心同名補丁區分；Nivqo Manager 維持 1.35.0，Morphe Patcher 維持正式版 1.15.1，不包含上游開發預覽版。
* **Facebook:** English: Syncs formal HushFacebook 0.12.0-nivqo.1 (88 patches), including frame stepping, Reels seek/progress controls, pinned bars, and Messenger notifications. Preserves Nivqo's two-way Messenger routing and completes all 88 Traditional Chinese Manager metadata entries.
* **Messenger:** English: Syncs formal HushMessenger 0.23.0-nivqo.1 (50 patches, 44 control keys). Adds auto-replies, custom fonts, swipe-up disappearing-message protection, ad-tracking controls, audio sharing fixes, and Traditional Chinese control descriptions. Supports only Messenger 582.0.0.61.92 (not 580/581).
* **General:** English: Nivqo Patches 0.7.0 combines 138 patches (Facebook 88 + Messenger 50), with duplicate names namespaced only in the combined bundle. Retains Manager 1.35.0 and formal Morphe Patcher 1.15.1.

## [0.6.0](https://github.com/SkillGodAk/Nivqo/commit/d119cddf3cef56883619ee15278a8602ec3260d7) (2026-10-11)

### New Features

* **Facebook:** Sync formal HushFacebook v0.10.0 with 87 patches (previously 70), including 582 support, internal Chats privacy controls, downloads, Reels, share panel and feed filtering. Core Traditional Chinese settings 926; Manager metadata 87 / 87.
* **Messenger:** Sync formal HushMessenger v0.22.0 with 43 patches and 37 controls (previously 33 patches), including message log, pure black dark theme, system camera, eligible original-video passthrough, icon unlocking and emoji fixes. Manager metadata 43 / 43.
* **General:** Nivqo Patches 0.6.0 combines 130 patch entries, namespacing seven shared Facebook/Messenger patch names without altering standalone core naming. Nivqo Manager updates to 1.35.0; Morphe Patcher remains 1.15.1.

## [0.5.0](https://github.com/SkillGodAk/Nivqo/commit/1d49a8224be6895070fc08a6ff5a90c93ffc0706) (2026-10-08)

### New Features

* **Facebook:** Nivqo Patches updates HushFacebook to 0.7.2-nivqo.1 with 70 patches. New controls include screenshots/screenshot detection, Instant Games ads, selectable hidden tabs, analytics uploads, Reels picture-in-picture, Marketplace seller profile access, HDR brightness, haptics and screen transitions, together with the formal v0.7.2 AI, ad, download/transcode, navigation, settings and compatibility changes. Nivqo Traditional Chinese core coverage is 609 / 609 and Manager Facebook metadata is 70 / 70.
* **Messenger:** Nivqo Patches keeps HushMessenger 0.21.0-nivqo.1 with 33 patches and 30 switchable controls, including the existing 580 / 581 support and Nivqo Traditional Chinese integration.
* **General:** Nivqo Patches 0.5.0 contains 103 total patch entries (Facebook 70 + Messenger 33). The combined build namespaces four duplicate Facebook/Messenger patch names without changing either standalone core.

## [0.4.0](https://github.com/SkillGodAk/Nivqo/commit/7598bc18d9bb8f6313a4a5c21e7d4ad51433a1c7) (2026-10-06)

### New Features

* **Facebook:** Nivqo Patches keeps HushFacebook 0.7.1-nivqo.1 with 60 patches and the existing Nivqo Traditional Chinese integration and Facebook / Messenger routing.
* **Messenger:** Nivqo Patches updates HushMessenger to 0.21.0-nivqo.1 with 33 patches and 30 switchable controls, adds Messenger 581.0.0.49.91 support alongside 580.0.0.49.91 for 37 arm64 builds total, adds Hide joined community chats, and expands AI sticker hiding and protected-media screenshot support. Nivqo Traditional Chinese settings coverage is 213 / 213 and Manager patch metadata coverage is 33 / 33.
* **General:** Nivqo Patches 0.4.0 contains 93 total patch entries (Facebook 60 + Messenger 33) and builds against Morphe Patcher 1.15.1 for Messenger compatibility.

## [0.3.0](https://github.com/SkillGodAk/Nivqo/commit/f627612ea08191d32a58f01addc28c27d32c4ce5) (2026-10-04)

### New Features

* **Facebook:** Nivqo Patches updates HushFacebook to 0.7.1-nivqo.1 with 60 patches, adds Facebook 581.0.0.45.58 / versionCode 475215365 support, and includes Force dark mode plus the v0.7.x Stories, Saved shortcut, supported-links, filtering, theme and save-flow improvements while preserving Nivqo Traditional Chinese and two-way Messenger routing.
* **Messenger:** Nivqo Patches keeps HushMessenger 0.14.0-nivqo.1 with 32 patches and its existing Nivqo Traditional Chinese integration.
* **General:** Nivqo Patches 0.3.0 contains 92 total patch entries (Facebook 60 + Messenger 32).

## [0.2.0](https://github.com/SkillGodAk/Nivqo/commit/e0e3d7c1b136dbfb792e24430d9885b6a60152f0) (2026-10-03)

### ✨ New Features

* **Facebook:** Nivqo Patches keeps HushFacebook 0.6.0-nivqo.1 with 59 patches.
* **Messenger:** Nivqo Patches updates HushMessenger to 0.14.0-nivqo.1 with 32 patches, including Native Bubbles, the optional chat slide animation, side-menu settings access, phone-native emoji rendering, and Nivqo Traditional Chinese settings/localization.
* **General:** The original Morphe Manager combined source is now Nivqo Patches 0.2.0 with 91 total patch entries (Facebook 59 + Messenger 32).

## [0.1.0](https://github.com/SkillGodAk/Nivqo/commit/3ab029fac57ce070fcf1aea6fc76a92db6aa9025) (2026-10-02)

### ✨ New Features

* **Facebook:** Nivqo Patches includes HushFacebook 0.6.0-nivqo.1 with 59 patches.
* **Messenger:** Nivqo Patches includes HushMessenger 0.7.0-nivqo.1 with 31 patches.
* **General:** Original Morphe Manager can add the combined Nivqo source with one repository URL: `https://github.com/SkillGodAk/Nivqo`.

# Changelog

## 2026-10-11 — Nivqo Manager 1.35.0 / Facebook 0.10.0 / Messenger 0.22.0

### Manager 正式更新

- 同步 Morphe Manager 正式 `v1.35.0`；維持 Nivqo 獨立名稱、Logo、`app.nivqo.manager`、自有簽章、自動更新通道及繁體中文。Morphe Patcher 維持 `1.15.1`。
- Facebook 正式 HushFacebook `0.10.0-nivqo.1`，`87 patches`、繁中設定 926 筆，保留 Messenger 雙向路由。
- Messenger 正式 HushMessenger `0.22.0-nivqo.1`，`43 patches`、`37 controls`，保留繁中／English／跟隨系統。
- Nivqo Patches `0.6.0`，共 `130 patches`，combined 七組重名已各自命名空間化。
- 保留先前的 stable `-nivqo.N` changelog／`trackingVersion` 首頁「更新／重新修補」規則；Manager 35 項精準回歸測試通過。
- Manager release versionName：`1.35.0`；versionCode：`39872057`。
- APK SHA-256：`91ADD536FE2728F28167D8D0DEF62151583122DD23740F35B87EE5BF56AF662A`。
- 既有簽章憑證 SHA-256：`FDEC7E04562314AB6CB90981AA7C88F5AFC145F65264D2D359E331F7A22E9D29`。

## 2026-10-08 — v1.34.0 replacement / stable core 更新提示修正

### Manager replacement

- 修正 `0.7.2-nivqo.1`、`0.21.0-nivqo.1` 這類 Nivqo 正式 revision 被 `ChangelogParser` 誤判為 prerelease，導致 stable channel 把 core changelog 濾掉、首頁不顯示「更新／重新修補」的問題。
- `-nivqo.N` 現在正確視為 stable revision；`dev` / `beta` / `rc` 等仍維持 prerelease。
- 已驗證 HushFacebook `0.7.1-nivqo.1 -> 0.7.2-nivqo.1` 會被判定為新版，且 Facebook scoped changelog 可觸發重新修補提示。
- Manager 顯示版本維持 `1.34.0`；update transport 提高至 `1.34.2`，VersionCode 提高至 `39866739`。
- APK SHA-256：`AB7EEDBD404985532948A9800C9771B1094AC471262E3D7C533208A6E21064F6`。
- Signer SHA-256 維持：`FDEC7E04562314AB6CB90981AA7C88F5AFC145F65264D2D359E331F7A22E9D29`。

## 2026-10-08 — v1.34.0 replacement / HushFacebook 0.7.2

### Facebook 核心

- HushFacebook 更新到 `0.7.2-nivqo.1`，只同步上游正式 `v0.7.2` / commit `4c102f39fd80e41c9f14b346885e8d7959d0b930`。
- Facebook 核心由 60 增至 70 patches；核心繁中覆蓋 `609 / 609`，Manager patch metadata `70 / 70`。
- 保留 Nivqo 語言選擇與 Facebook 頂部 Messenger 圖示雙向路由。
- HushMessenger 維持 `0.21.0-nivqo.1` / 33 patches。
- Nivqo Patches 更新到 `0.5.0`，Facebook 70 + Messenger 33 = `103 patches`。

### Manager replacement

- Manager 顯示版本維持 `1.34.0`，更新 transport 為 `1.34.1`，VersionCode 提高到 `39866700`。
- 修正離線首次啟動 Messenger seed 路徑仍指向 `0.14.0` 的歷史問題；內建 seed 現為 HushFacebook 0.7.2 + HushMessenger 0.21.0。
- APK SHA-256：`542DD647947EEEFF58E5854091A85026F1CE3BF3210E79C51592A00CC4B938F1`。
- Signer SHA-256 維持：`FDEC7E04562314AB6CB90981AA7C88F5AFC145F65264D2D359E331F7A22E9D29`。


## 2026-10-06 — v1.34.0

### Manager 同步

- Nivqo Manager 基底由 Morphe Manager `1.33.0` 同步到正式 `1.34.0` / commit `a0e19e5e2d3c2cdc5172d760a2699a079d08b430`。
- Morphe Patcher 同步到正式 `1.15.1` / commit `812e96eaac173cd058ba49e242325371959befae`。
- 保留 Nivqo package `app.nivqo.manager`、GitHub Manager 更新通道、HushFacebook / HushMessenger 遠端核心、自有繁中 metadata、WorkManager 背景更新與 Firebase / Google Services 移除。
- 跟進 1.34.0 的內建更新流程、私人 GitHub patch source + PAT、重新簽章 App Links 引導／還原、首頁卡片與 changelog/update badge 修正，以及 patch source / patcher / installer 效能與穩定性改善。

### 核心

- HushFacebook 維持 `0.7.1-nivqo.1` / 60 patches。
- HushMessenger 更新為 `0.21.0-nivqo.1` / 33 patches，支援 Messenger 580 / 581 共 37 個 arm64 builds，新增「隱藏已加入的社群聊天」，並擴充 AI 貼圖隱藏與受保護媒體截圖。
- HushMessenger 核心設定繁中覆蓋 `213 / 213`；Manager patch metadata `33 / 33`。
- Nivqo Patches 更新為 `0.4.0`，Facebook 60 + Messenger 33 = 93 patches。

### APK

- `Nivqo-Manager-1.34.0-20261006-release.apk`
- Version code：`39864046`
- APK SHA-256：`846A424CB72A31A9CBE2FD6D66FC9AC92571BFB1DBED467D39D1CD7F7DB44DEB`
- Signer SHA-256：`FDEC7E04562314AB6CB90981AA7C88F5AFC145F65264D2D359E331F7A22E9D29`


## 2026-10-02 — HushFacebook 0.6.0 + v1.33.0 replacement

### HushFacebook

- 同步上游正式 Release v0.6.0 / commit 22ae40c9c4ab574c0b36caed28b31ae608359446；不納入 v0.6.0 發布後的 main commit。
- Nivqo 核心版本更新為 0.6.0-nivqo.1，bundle 共 59 個 patch。
- 相較 Nivqo 前一版新增 5 個 patch metadata：隱藏貼文下方的 Meta AI 問題、隱藏 Feeds 標題列、保留貼文日期、支援 x86 裝置啟動、分頁列置底。
- 保留 Nivqo 的繁體中文／English 介面、介面語言選擇，以及 Facebook 頂部 Messenger 圖示雙向路由。
- HushFacebook Manager patch metadata 繁中覆蓋更新為 59 / 59。
- 正式 bundle SHA-256：E6B35A3E1692C8A873ADD2BD67894FA051119D9E20B7B0EDAAF403F906B6E538。

### Manager replacement

- Manager 顯示版本維持 1.33.0，同版 replacement 內建 HushFacebook 0.6.0-nivqo.1 離線 seed。
- 修正 HushFacebook 更新 manifest 若帶 UTF-8 BOM 時，Manager 解析失敗並在「無法下載變更紀錄」畫面顯示整段 raw JSON 的問題。
- JSON 更新回應現在會在解析前移除 BOM；raw.githubusercontent.com 的 bundle manifest 與 changelog 請求也加入每分鐘 cache-buster，避免發版後仍讀到舊 CDN 快取。
- Repo 加入公開更新 JSON pre-push 驗證：BOM、無效 JSON 或兩份 app-release.json 不一致時拒絕 push。
- 修正首頁「重新修補」更新標記只比較 MPP 內部 base version 的問題；遠端核心現在會記錄完整 release signature，例如 `0.6.0-nivqo.1`。
- 同一上游 base 的 Nivqo revision 也會被視為更新，例如 `0.6.0 < 0.6.0-nivqo.1 < 0.6.0-nivqo.2`，因此 Facebook 與 Messenger 的首頁更新提示邏輯一致。
- 新 versionCode：39858618；可直接覆蓋既有 v1.32.0 與舊 v1.33.0。
- APK SHA-256：0FA12110549EA855F30FEE395A956791EF850506CAA18C3EE10E58F7B8978B62。
- APK 簽章憑證維持不變。

## 2026-10-01 — v1.33.0

### Manager 同步

- Nivqo Manager 基底由 Morphe Manager `1.32.0` 同步到正式 `1.33.0`。
- Morphe Patcher 同步到正式 `1.15.0`。
- 保留 Nivqo 自己的 package `app.nivqo.manager`、GitHub Manager 更新通道、HushFacebook / HushMessenger 遠端核心更新、WorkManager 背景更新與 Firebase / Google Services 移除。
- 跟進 Morphe 1.33.0 的新版 UI、App 語言系統、內容翻譯、patcher / split 合併效能與新版 patching flow。
- Nivqo 固定繁中 patch metadata 已調整為配合 Morphe 1.33.0 的 App 語言；其他語言仍使用 Morphe 1.33.0 原生內容翻譯流程。
- v1.33.0 覆蓋版完成 Manager 全 APK 品牌巡檢：使用者可見的 Manager 品牌統一為 Nivqo；Morphe 僅保留於上游來源標示、Credits、LICENSE／NOTICE 與必要技術相容識別。
- Launcher／About 圖示改為 Nivqo N，保留原 v1.33 的背景與藍綠配色；`Morphe Patches（上游）` 改用中性來源圖示。
- Manager 更新加入 `version_code` 握手；v1.32.0、舊 v1.33.0 與前一個 v1.33 replacement 均可升級到最新覆蓋版，最新覆蓋版本身不會重複提示自己更新。

### 繁體中文修正

- HushFacebook 現行 54 個 patch：名稱／說明繁中覆蓋 `54 / 54`。
- HushMessenger 現行 31 個 patch entry；核心設定文字繁中覆蓋已補齊，v1.33.0 replacement APK 也已更新，Manager 內名稱／說明繁中覆蓋 `31 / 31`。
- 修正先前更新 core 後，Manager 新增 patch 項目仍顯示英文的問題。

### 核心

- HushFacebook 現行核心為 `0.5.0-nivqo.2`，恢復「關閉外部 Messenger」時直接開啟 Facebook 內建 Chats / InboxActivity，略過 Meta 的 Messenger 跳轉詢問。
- HushMessenger 更新為 `0.7.0-nivqo.1`，只同步上游正式 Release `v0.7.0` / commit `1756352d6884c88122f73d5e212180abdd75f517`；未納入 v0.7.0 發布後的 `main` commit。新增 Material You 主題、匿名觀看限時動態、儲存任何限時動態，並擴充好友建議／成長提示隱藏範圍。
- 兩個核心的內建離線 seed 與公開更新 bundle SHA-256 已一致驗證。

## 2026-09-30 — Core channel update

Manager 版本維持 `v1.32.0`；本次只更新可由 Nivqo 自動取得的插件核心。

### HushFacebook

- 更新到 HushFacebook `0.5.0`，跟進上游 main `6d312196bc9ae8a7c9bd77f936c60b6e6de579d2`。
- 最新 bundle 共 54 個 patch。
- 移除 Nivqo 舊的 Facebook → Messenger 自製跳轉 hook，改用上游正式 `Open the Messenger app` 開關。
- 上游新增／改寫的可見設定文字已補齊繁體中文；繁中表涵蓋 490 個上游字串，另含 5 個 Nivqo 語言選擇字串。
- Nivqo 核心通道版本：`0.5.0-nivqo.1`。

### HushMessenger

- 更新到 HushMessenger `0.6.0`，跟進上游 main `4b259a712e1b3c90edb7d0262d2b7d23bf45b093`。
- 最新 `patches-list.json` 共 28 個 patch entry。
- 支援 Messenger `580.0.0.49.91` 的 21 個 arm64 `versionCode`。
- 移除 Nivqo 舊的 `SettingsEntry / SettingsEntryHooks`，改用上游正式的 Messenger「選單」列、Patch 控制快捷鍵與「隱藏應用程式清單圖示」。
- 語言切換改為選項式：先選「跟隨系統 / 繁體中文 / English」，按「套用」後才切換，不再點一下直接輪切。
- 最新設定文字繁中完整性：157 / 157 key，placeholder 0 錯誤。
- Nivqo 核心通道版本：`0.6.0-nivqo.1`。

## 2026-09-29 — v1.32.0

- HushFacebook / HushMessenger 改用 Nivqo GitHub 遠端更新通道。
- 插件核心預設啟用自動更新。
- APK 內建 `.mpp` 改為離線／首次啟動 seed，不再覆蓋遠端更新後的核心。
- Nivqo Manager 啟用自我更新，來源改為 `SkillGodAk/Nivqo` 的 `app-release.json` 與 GitHub Releases。
- 移除原 Morphe Firebase / Google Services 設定；Nivqo 背景更新通知改由 WorkManager 輪詢，不再包含或使用原專案的 Google API key。

## 初始公開內容

首個 Nivqo 公開版本。

### Manager

- 正式品牌改為 Nivqo。
- 正式 package 改為 `app.nivqo.manager`。
- 內建 HushFacebook / HushMessenger patch bundle。
- 繁體中文 / English 使用流程。
- 不預置作者私人 patch signing key。
- Manager 更新來源改為 Nivqo 自己的 GitHub 更新通道，避免與原始 Morphe 更新來源混用。

### Facebook

- HushFacebook 繁體中文化。
- 保留影片 / Reels / Stories 下載等上游功能。
- Facebook / Messenger 跳轉控制。
- Facebook 設定頁整合 HushFacebook 設定入口。

### Messenger

- HushMessenger 繁體中文化。
- HushMessenger 設定入口直接整合在 Messenger 內。
- 支援 Messenger 580.0.0.49.91 的 arm64 versionCode：
  - `346013387`
  - `346013440`
  - `346013442`

### 相容性

Facebook：

- 580.0.0.51.74 — `475019344`
- 577.0.0.50.72 — `474426275`

使用者必須確認 `versionCode`，不能只看 versionName。