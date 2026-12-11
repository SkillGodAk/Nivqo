# Sources and Credits

Nivqo 是第三方衍生與整合專案。以下列出主要上游來源。

## SysAdminDoc

特別感謝 [SysAdminDoc](https://github.com/SysAdminDoc) 對 Facebook / Messenger patch 的開源工作。

### HushFacebook

- Upstream: https://github.com/SysAdminDoc/HushFacebook
- Nivqo 主要修改：完整繁體中文化與介面語言選擇；Facebook 頂部 Messenger 按鈕可在外部 Messenger 與 Facebook 內建聊天室之間切換
- 同步上游正式 Release：`v0.27.0` / commit `382ed32081de4cceae085ce058600b166c4fa302`
- 更新政策：預設只同步正式 Release／Tag；上游 main、未發版 commit 與 prerelease 不自動納入。
- 原始授權與 NOTICE 保留於 `source/hushfacebook`

### HushMessenger

- Upstream: https://github.com/SysAdminDoc/HushMessenger
- Nivqo 主要修改：完整繁體中文化與介面語言選擇；設定入口改採上游正式 Menu 列 / Patch 控制 / 可隱藏 app drawer icon，不再保留舊 Nivqo 自製 SettingsEntry
- 同步上游正式 Release：`v0.32.0` / commit `c3c1d4e6045301f17cc33679899ec0cbed45659c`
- 更新政策：預設只同步正式 Release／Tag；上游 `main`、未發版 commit 與 prerelease 不自動納入。
- 原始授權與 NOTICE 保留於 `source/hushmessenger`

Messenger 目標版本為 `588.1.0.66.98`。支援的 versionCode 以 `source/hushmessenger/patches/src/main/kotlin/app/hushmessenger/patches/MessengerTarget.kt` 為準。

## Morphe

Nivqo Manager 基於 Morphe Manager 與其相關元件。

- Morphe Manager: https://github.com/MorpheApp/morphe-manager
- Morphe organization: https://github.com/MorpheApp
- Morphe Patcher: `source/morphe-patcher`
- Morphe Library: `source/morphe-library`
- Morphe patches Gradle plugin: `source/morphe-patches-gradle-plugin`
- JADB: `source/jadb`


本機專案同步的正式版本

- Morphe Manager `v2.10.2` / commit `8e4bd6b53f02f7a1140de6d44a26e3e7e5d195c8`
- Morphe Patcher `v2.8.2` / commit `b3ec1e5994373d952c22a72942fab29b100cf672`

Nivqo 使用獨立品牌與 package `app.nivqo.manager`，用來清楚區分本專案與原始 Morphe 版本。

## Meta / Facebook / Messenger

Nivqo 與 Meta 無官方關係。

Facebook、Messenger、Meta 名稱只用來描述：

- patch 的目標應用程式
- 相容版本
- 使用方式

GitHub Releases 不提供或重新散布完整 Facebook / Messenger APK。

## 授權

本倉庫包含多個上游專案，可能有不同授權條款。每個 source 子目錄內的原始 `LICENSE` / `NOTICE` 優先適用於該元件。

Nivqo 對 GPL 衍生元件所做的修改依適用的 GPLv3 條款提供。

Nivqo 的存在與修改不代表任何上游作者對本專案提供官方支援、認證或背書。