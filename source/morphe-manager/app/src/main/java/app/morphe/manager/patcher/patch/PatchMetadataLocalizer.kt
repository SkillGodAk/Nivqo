package app.morphe.manager.patcher.patch

import app.morphe.manager.util.AppLocale
import java.util.Locale

/**
 * Display-only Traditional Chinese translations for Morphe, HushFacebook and HushMessenger patch metadata.
 *
 * Patch keys stay exactly as declared by the bundle. Unknown/new patches fall back to the bundle's
 * English metadata, so source updates remain usable before this table is refreshed.
 */
object PatchMetadataLocalizer {
    private data class Zh(val name: String, val description: String)

    private val categories = mapOf(
        "Interface" to "介面",
        "Privacy" to "隱私",
        "Ads" to "廣告",
        "Feed" to "動態消息",
        "Downloads" to "下載",
        "Settings" to "設定",
        "Fixes" to "修正",
        "Links and bubbles" to "連結與聊天泡泡",
        "Stickers" to "貼圖",
        "Navigation" to "導覽",
        "Inbox" to "收件匣",
        "Conversations" to "對話",
        "Calls" to "通話",
        "Stories" to "限時動態",
        "Marketplace" to "Marketplace",
    )

    private val zh = mapOf(
        "Friends no longer on your list" to Zh("不再是好友的名單", "每次滑到完整好友列表底端時，記錄本機好友名單，下次查看時顯示已不在名單中的人。無法區分刪除好友與帳號停用。"),
        "Pick the app icon" to Zh("選擇應用程式圖示", "在外觀設定切換桌面圖示，不必重新修補。可選擇修補時的圖示、Facebook 原本圖示、HushFacebook 彩色或黑白標誌，以及黑白配色的 Facebook 圖示。離開 Facebook 後生效，可能需從應用程式清單重新加入捷徑。"),
        "Save files to Downloads" to Zh("將檔案儲存至下載資料夾", "將從貼文下載的 PDF、文件等存到手機下載資料夾，方便檔案管理員開啟。預設開啟。"),
        "Search inside profiles" to Zh("搜尋個人檔案或粉絲專頁", "讓個人檔案與粉絲專頁頂部搜尋僅查詢該頁面內容。"),
        "Ask before messaging people you don't know" to Zh("傳訊給陌生人前確認", "傳訊給非好友時要求五秒內再次點擊傳送確認；群組、粉絲專頁與已傳訊給你的對象不受影響。"),
        "Hide Add friend" to Zh("隱藏新增好友", "隱藏非好友聊天室頂部的新增好友按鈕，仍可從聊天詳細資料新增。"),
        "Hide Customize" to Zh("隱藏自訂按鈕", "隱藏個人及群組聊天室詳細資料頁面的自訂按鈕。"),
        "Hide games in calls" to Zh("隱藏通話遊戲", "隱藏視訊通話中的遊戲功能，下次通話生效。"),
        "Hide people you don't know in search" to Zh("搜尋時隱藏陌生人", "輸入搜尋詞時隱藏非好友，仍顯示好友和群組。"),
        "Hide the new message button" to Zh("隱藏新增訊息按鈕", "隱藏聊天列表頂部的新增訊息按鈕，仍可搜尋聯絡人開始聊天。"),
        "Keep taps in the chat preview" to Zh("聊天預覽保留點擊操作", "長按聊天預覽時，點擊預覽不再直接開啟聊天，可操作預覽內的按鈕。"),
        "Mark as read stays on this phone" to Zh("標記已讀僅在本機生效", "清除本機聊天未讀標記，不向對方傳送已讀通知；新訊息會恢復未讀顯示。"),
        "Scheduled messages" to Zh("排程訊息", "長按聊天設定發送時間，到時由本手機透過 Messenger 通知回覆傳送；手機必須開機，可檢視及取消待傳訊息。"),
        "See-through tab bar" to Zh("半透明分頁列", "調整浮動分頁列的透明度，保留圖示與選取狀態。重新啟動後生效。"),
        "Select all chats" to Zh("選取所有聊天", "在選取聊天模式加入全選／取消全選，作用於目前已載入的聊天。"),
        "Show Menu tab" to Zh("顯示選單分頁", "讓使用側邊選單的帳號顯示底部選單分頁。重新啟動後生效。"),
        "Show Remove contact" to Zh("顯示移除聯絡人", "在非好友的選單恢復移除聯絡人選項，不會封鎖對方。"),
        "Smaller stories row" to Zh("縮小限時動態列", "依指定比例縮小聊天列表上方的限時動態與便利貼。"),
        "Unsend several messages" to Zh("收回多則訊息", "在收回訊息對話框加入多選功能，逐則收回已選取的自己傳送的訊息。"),
        "Your own chat sounds" to Zh("自訂聊天音效", "選擇自訂傳送、送達及應用程式內音效，不需重新修補。"),
        "Chat background" to Zh("聊天背景", "自訂 Facebook 內建聊天室背景，支援全域、個別聊天室及雙色漸層。僅影響本機顯示。"),
        "Share to Facebook chats" to Zh("分享至 Facebook 聊天室", "在 Android 分享選單加入 Facebook 聊天室入口，將圖片或影片儲存至相簿、文字或連結複製至剪貼簿，再開啟聊天室。"),
        "Appear offline" to Zh("顯示離線", "不向其他人顯示自己的上線狀態，仍可查看其他人的上線狀態。"),
        "Block Meta AI chats" to Zh("阻止 Meta AI 聊天", "阻止開啟與 Meta AI 或其他 AI 機器人的對話；含 AI 的群組仍可開啟。"),
        "Block screenshots in chats" to Zh("禁止聊天室截圖", "禁止本機在開啟的聊天室截圖或錄影，並隱藏最近使用應用程式預覽。不限制對方手機。"),
        "Chat bar buttons in the + menu" to Zh("將聊天工具移至＋選單", "將相機、相簿及麥克風按鈕移至＋選單。"),
        "Custom chat sounds" to Zh("自訂聊天音效", "在進階修補模式選擇傳送、送達及接收訊息的音效檔（OGG、MP3、M4A 或 WAV，每個不超過 1 MB）。"),
        "Hide Create story" to Zh("隱藏建立限時動態", "隱藏聊天列表上方的建立限時動態區塊，自己的限時動態與便利貼也會一併隱藏。"),
        "Hide Suggested in search" to Zh("隱藏搜尋建議", "隱藏輸入搜尋詞前顯示的建議聯絡人，不影響搜尋結果。"),
        "Hide messages with your words" to Zh("隱藏含指定詞語的訊息", "以逗號分隔指定詞語，符合的接收訊息顯示為隱藏且不通知，不刪除訊息。"),
        "Hide profile menu items" to Zh("隱藏個人檔案選單項目", "自訂點擊聊天訊息旁頭像時要隱藏的選單項目。"),
        "Hide recent reels in search" to Zh("隱藏搜尋中的近期 Reels", "隱藏輸入搜尋詞前顯示的近期觀看 Reels。"),
        "Hide tab labels" to Zh("隱藏分頁文字", "僅顯示底部分頁圖示，保留螢幕閱讀器的名稱。"),
        "Invisible buttons" to Zh("透明按鈕", "將指定按鈕設為透明或半透明，保留原位置、大小及點擊功能。"),
        "Keep a renamed copy working" to Zh("維持重新命名副本運作", "維持使用其他套件名稱的 Messenger 副本相容性。"),
        "Mark chats read on this phone" to Zh("僅在本機標為已讀", "啟用隱藏已讀回條時，清除本機已開啟聊天室的未讀顯示，不傳送已讀狀態。"),
        "Offer View once in every chat" to Zh("在所有聊天提供限看一次選項", "在聊天室相簿中提供限看一次選項；實際接收端行為由 Meta 決定。"),
        "Paste a photo into the chat" to Zh("貼上照片至聊天輸入框", "將貼上的照片放入訊息輸入框，按下傳送後才送出。"),
        "Play video links in the chat" to Zh("在聊天室播放影片連結", "透過來源網站的播放器在聊天室內播放支援的影片連結。"),
        "Put your words above the photo" to Zh("將文字放在照片上方", "附加圖片或影片時，將已輸入的文字先作為獨立訊息傳送。"),
        "Quiet mode" to Zh("安靜模式", "暫停 Messenger 聲音與震動，可設定時段及例外聯絡人；仍會接收訊息和來電。"),
        "Screen refresh rate" to Zh("螢幕更新率", "選擇 Messenger 要求的螢幕更新率。"),
        "Show Instants tab" to Zh("顯示 Instants 分頁", "在底部導覽列加入 Instants 分頁。"),
        "Show pinned messages" to Zh("顯示置頂訊息", "在聊天室名稱下方顯示置頂訊息列。"),
        "Show settings tab" to Zh("顯示設定分頁", "在底部加入 Messenger 帳戶設定分頁，重新啟動後生效。"),
        "Show the 40-character code option" to Zh("顯示 40 字元復原碼選項", "在訊息儲存設定顯示 40 字元復原碼選項。"),
        "Skip passkey sign-in" to Zh("改用其他登入確認方式", "登入時不提供本機通行密鑰，改用 Facebook 提供的其他登入確認方式；也會影響加密備份使用通行密鑰。"),
        "Sound in the open chat" to Zh("開啟聊天室時播放訊息音效", "在目前開啟的聊天室收到訊息時播放應用程式內音效，仍遵守靜音設定。"),
        "Stop attention time logging" to Zh("停用注意時間記錄", "停用離開頁面時送出的頁面停留及互動時間統計。"),
        "Swipe between tabs" to Zh("滑動切換分頁", "在聊天列表左右滑動切換可見分頁。"),
        "Thin story rings" to Zh("細版限時動態圓環", "將頭像外的限時動態圓環寬度減半。"),
        "Translucent chat bars" to Zh("半透明聊天工具列", "讓聊天頂部及輸入列呈半透明模糊效果，需要 Android 12 以上。"),
        "Typing in your chat list" to Zh("在聊天列表顯示輸入狀態", "在對方輸入訊息時於聊天列表顯示輸入中。"),
        "Write longer notes" to Zh("撰寫更長便利貼", "允許輸入超過 60 字元的便利貼。"),
        "Your own tab icons" to Zh("自訂分頁圖示", "使用線條圖示或自訂圖片替換底部分頁圖示，重新啟動後生效。"),
        // Disambiguate shared Facebook/Messenger patch names in combined Nivqo Patches.
        "Messenger · Allow screenshots" to Zh(
            "Messenger · 允許截圖",
            "允許 Messenger 在原本受限制的頁面截圖或錄製畫面。"
        ),
        "Messenger · Hide read receipts" to Zh(
            "Messenger · 隱藏已讀回條",
            "讀取聊天訊息時不傳送已讀標記，依照 Messenger 的相關設定運作。"
        ),
        "Messenger · Hide tab badges" to Zh(
            "Messenger · 隱藏分頁徽章",
            "隱藏 Messenger 底部分頁上的通知數字徽章。"
        ),
        "Messenger · Hide typing indicator" to Zh(
            "Messenger · 隱藏正在輸入",
            "不向對方顯示自己正在輸入訊息的狀態。"
        ),
        "Messenger · Material You theme" to Zh(
            "Messenger · Material You 主題",
            "依照手機主題色調整 Messenger 的部分介面顏色。"
        ),
        "Messenger · Restore screens on re-signed builds" to Zh(
            "Messenger · 修復重新簽署後的畫面",
            "改善重新簽署的 Messenger 開啟聊天室或連結時出現空白畫面的問題。"
        ),
        "Messenger · Unlock app icons" to Zh(
            "Messenger · 解鎖 App 圖示",
            "可使用 Messenger 提供的其他啟動圖示樣式。"
        ),
        "Messenger · View stories anonymously" to Zh(
            "Messenger · 匿名查看限時動態",
            "觀看限時動態時不立即傳送自己的觀看記錄。"
        ),
        "Messenger · Clone install under another package name" to Zh("Messenger · 複製安裝並更換套件名稱", "使用不同套件名稱建立 Messenger 複製版，依指定 Facebook 套件連結與原版並存。"),
        // Messenger 0.30.0 formal new patches
        "Bigger chat preview" to Zh("放大聊天預覽", "長按聊天室時提供更大的對話預覽，可捲動查看更多訊息，操作選單也可獨立捲動。"),
        "Blur behind menus" to Zh("模糊選單背景", "開啟聊天長按選單或彈出選單時柔化背後畫面，支援 Android 12 以上部分裝置。"),
        "Fix videos in chat heads" to Zh("修復聊天泡泡影片畫面", "修正聊天泡泡內影片顯示黑色區塊或關閉後殘留於畫面的問題。"),
        "Floating tab bar" to Zh("浮動底部分頁列", "讓 Messenger 的底部分頁列以浮動樣式顯示，支援情況依頁面而定。"),
        "Hide Stories tab" to Zh("隱藏限時動態分頁", "在重新開啟 Messenger 後隱藏底部的限時動態分頁。"),
        "Hide chat menu items" to Zh("隱藏聊天長按選單項目", "自訂長按聊天室清單後的操作選單，將不常用的項目隱藏。"),
        "Hide the tab bar while scrolling" to Zh("滑動時隱藏分頁列", "捲動聊天清單時將底部分頁列移開，上滑時重新顯示。"),
        "Live captions on calls" to Zh("通話即時字幕", "使用手機語音辨識顯示通話中的即時字幕，在支援裝置上可翻譯或朗讀。"),
        "Send Instants from your gallery" to Zh("從相簿傳送 Instant", "從手機相簿選取圖片並以 Instant 形式分享，不需要當場拍照。"),
        "Special contacts" to Zh("特別關注聯絡人", "可追蹤特定聊天對象的線上、離線或輸入狀態，並僅將相關紀錄保存在此裝置。"),
        "Video buffer" to Zh("影片緩衝大小", "調整影片播放前與播放中的預載量。低可加快開始播放並節省流量，中與最大可增加緩衝，改善慢速網路的播放體驗。預設使用 Facebook 設定，可於影片與音訊設定調整。"),
        // Facebook 0.23.0 formal new patches
        "Ask before a like" to Zh(
            "按讚與追蹤前確認",
            "按下貼文、Reels 或留言的讚，以及部分追蹤按鈕時先詢問是否繼續，避免誤觸。"
        ),
        "Fold long text" to Zh(
            "摺疊過長貼文與留言",
            "可將較長的貼文或留言設定為顯示 1 至 20 行，點選查看更多後再展開全文。"
        ),
        "Hide profile pictures" to Zh(
            "隱藏個人頭像",
            "可隱藏貼文、留言與 Reels 的大頭貼，分別調整大小，或將貼文、留言、好友名單和 Reels 的大頭貼改成圓角方形。預設關閉。"
        ),
        "Hide story rings" to Zh(
            "隱藏限時動態外框",
            "移除個人頭像周圍的限時動態或直播彩色圓環，保留其他顯示元素。"
        ),
        "Keep playing in the background" to Zh(
            "背景繼續播放影片",
            "手動播放的影片在切換至其他應用程式時仍能持續播放聲音，並透過通知控制暫停。"
        ),
        "Post menu items" to Zh(
            "自訂貼文選單項目",
            "可隱藏貼文與 Reels 三點選單不常用的項目，例如感興趣、不感興趣和投放。另可讓選單第一次點擊就完整展開，或改用霧面玻璃外觀。預設不隱藏任何項目。"
        ),
        "Saved button in search" to Zh(
            "搜尋列加入已儲存按鈕",
            "在搜尋列末端加入已儲存入口，方便快速查看收藏的貼文和影片。"
        ),
        "Skip location prompts" to Zh(
            "略過定位服務提示",
            "略過 Facebook 登入後要求開啟定位服務的頁面，不變更手機原有的定位權限設定。"
        ),
        // New patches in November 2026 formal FB 0.21 / MSG 0.29
        "Clean up the story viewer" to Zh(
            "清理限時動態畫面",
            "可隱藏限時動態中的音樂與特效來源、訂閱與追蹤按鈕、建議回覆、回覆欄、接續卡片與推薦提問。也可加上底部進度條、以滑動取代立方體轉場，並為缺少時間的動態補上發布時間。預設關閉。"
        ),
        "Open in Facebook from the share menu" to Zh(
            "從分享選單用 Facebook 開啟",
            "在 Android 分享選單加入「在 Facebook 開啟」，從其他應用程式直接開啟 Facebook 連結。"
        ),
        "Photo carousel" to Zh(
            "貼文照片輪播",
            "將貼文中的多張照片與影片改成左右滑動的輪播列，並顯示目前張數。"
        ),
        "Remove the gap above Marketplace listings" to Zh(
            "移除 Marketplace 頂部空白",
            "移除部分手機在 Marketplace 商品頁頂部出現的不必要空白區。"
        ),
        "Search posts tab" to Zh(
            "恢復搜尋貼文分頁",
            "可在搜尋結果加回貼文與影片分頁，並移除 Meta AI 分頁。各項可在搜尋設定獨立切換。"
        ),
        "Story viewer taps" to Zh(
            "限時動態點按控制",
            "可點選限時動態中央暫停或繼續播放，或改成雙擊才切換下一則。"
        ),
        "Translate posts" to Zh(
            "翻譯外語貼文",
            "使用 Google 翻譯處理外語貼文，可顯示翻譯入口或自動翻譯。"
        ),
        "Allow landscape" to Zh(
            "允許橫向顯示",
            "讓 Messenger 配合手機自動旋轉，在支援的聊天畫面使用橫向介面。"
        ),
        "Ask before a call" to Zh(
            "撥號前再次確認",
            "點擊聊天頂部的語音或視訊通話按鈕時先顯示確認，避免誤撥。"
        ),
        "Customize message actions" to Zh(
            "自訂訊息操作選單",
            "調整長按訊息後各個操作按鈕的顯示順序，並隱藏不常用的功能。"
        ),
        "Hide call buttons" to Zh(
            "隱藏通話按鈕",
            "隱藏聊天室頂部的語音與視訊通話按鈕，仍可接聽來電或加入通話。"
        ),
        "Hide chosen chats" to Zh(
            "隱藏指定聊天室",
            "可從聊天列表隱藏選定對話，並在設定中恢復；不會自動關閉通知。"
        ),
        "Hide pictures on the Blocked list" to Zh(
            "隱藏封鎖清單頭像",
            "在隱私設定的封鎖名單中隱藏個人頭像，姓名與解除封鎖功能仍保留。"
        ),
        "Jump to the first message or a date" to Zh(
            "跳到首則訊息或指定日期",
            "長按聊天室頂部名稱，可要求跳到最早訊息或指定日期；僅能回溯 Messenger 可載入的紀錄。"
        ),
        "Keep chat pop-ups" to Zh(
            "保留聊天通知彈出視窗",
            "避免 Messenger 自動永久停用訊息彈出通知；仍須遵守 Android 系統通知設定。"
        ),
        "Keep the search bar" to Zh(
            "恢復聊天列表搜尋列",
            "當 Messenger 將搜尋欄改成圖示時，可恢復頂部完整搜尋列。"
        ),
        "Notify for restricted chats" to Zh(
            "受限聊天室照常通知",
            "讓受限制聯絡人的新訊息照常顯示通知，已靜音的對話仍保持靜音。"
        ),
        "Preview chats on long press" to Zh(
            "長按預覽聊天室",
            "長按聊天列表中的對話，可先預覽訊息而不直接進入聊天室。"
        ),
        "Record calls" to Zh(
            "錄製 Messenger 通話",
            "通話時顯示錄音按鈕，將錄音保存至手機的錄音資料夾；使用前請留意當地法律與通話者同意。"
        ),
        "Save button for voice messages" to Zh(
            "語音訊息加入儲存按鈕",
            "長按單則語音訊息可直接儲存音檔，不必開啟自動儲存全部語音訊息。"
        ),
        "Search saved messages" to Zh(
            "搜尋手機已儲存的訊息",
            "在未端對端加密的對話中搜尋本機已載入的歷史訊息，無法搜尋尚未載入的內容。"
        ),
        "Show People tab" to Zh(
            "恢復聯絡人分頁",
            "在 Messenger 底部導覽列恢復「聯絡人」分頁，適用於原本被隱藏的帳號。"
        ),
        "Unlock app themes" to Zh(
            "解鎖更多聊天主題",
            "允許在 Messenger 提供的主題中自由選擇，並支援淺色模式自訂顏色。"
        ),
        "Your own home header" to Zh(
            "自訂聊天列表頂部標題",
            "將 Messenger 聊天列表頂部標誌換成自己輸入的文字或選取的圖片。"
        ),
        // Nivqo localized patch descriptions for November 2026 formal Hush cores
        "Local profile counts" to Zh(
            "自訂個人檔案數字",
            "在自己手機的個人檔案上顯示自訂好友、粉絲與追蹤人數，不會更動 Facebook 伺服器上的真實資料。"
        ),
        "Round stories tray" to Zh(
            "圓形限時動態列",
            "將首頁限時動態縮圖改成圓形排列，可自訂縮圖大小。"
        ),
        "Search date range" to Zh(
            "搜尋日期範圍",
            "搜尋貼文時可選擇開始與結束月份，縮小貼文日期範圍。"
        ),
        "See who shared" to Zh(
            "查看誰分享了貼文",
            "在貼文選單新增查看分享者的選項，開啟 Facebook 原本的分享人員清單。"
        ),
        "Android Auto messages" to Zh(
            "Android Auto 訊息支援",
            "讓 Android Auto 朗讀 Messenger 訊息，並透過語音輸入回覆。"
        ),
        "Messenger · GmsCore support" to Zh(
            "Messenger · GmsCore 通知支援",
            "讓使用 microG-RE 的手機透過 GmsCore 接收 Messenger 推播；使用原生 Google Play 服務的裝置不必啟用。"
        ),
        "GmsCore support" to Zh(
            "GmsCore 通知支援",
            "讓使用 microG-RE 的手機透過 GmsCore 接收 Facebook 推播；一般 Google Play 服務裝置不必啟用。"
        ),
        "Hide the Instants button" to Zh(
            "隱藏 Instants 按鈕",
            "隱藏聊天列表及聊天標題附近的 Instants 加號按鈕。"
        ),
        "Put gallery picks in the chat" to Zh(
            "相簿選取項目直接進入聊天",
            "使用系統相簿挑選照片或影片後，直接加入原本聊天的輸入欄，不跳到額外的傳送頁面。"
        ),
        "Save voice messages you play" to Zh(
            "儲存播放過的語音訊息",
            "播放語音訊息時，同步儲存音訊檔至手機的 Recordings/Messenger 資料夾。"
        ),
        // Nivqo translations for the formal October 28 upstream sync (Manager 2.2 / FB 0.19 / MSG 0.27)
        "Badge and logo colors" to Zh(
            "徽章與標誌顏色",
            "可自訂分頁通知數字徽章與首頁 Facebook 標誌的顏色。未設定時保留原本顏色。"
        ),
        "Don't save search history" to Zh(
            "不儲存搜尋紀錄",
            "避免將新搜尋的關鍵字、從搜尋開啟的頁面或個人檔案加入歷史紀錄；已儲存的紀錄需自行清除。"
        ),
        "Double tap to skip" to Zh(
            "雙擊快轉或倒轉",
            "在影片或 Reels 左右側雙擊，可倒轉或快轉 10 秒；短影片為 5 秒。"
        ),
        "Hide profile notes" to Zh(
            "隱藏個人檔案便條",
            "隱藏個人檔案照片上的便條與自己的「分享想法」提示。"
        ),
        "Home header text" to Zh(
            "自訂首頁標題",
            "將 Facebook 首頁頂部標誌換成自訂文字或圖片；未設定時維持原標誌。"
        ),
        "Keep feed videos muted" to Zh(
            "動態影片預設靜音",
            "每次開啟 Facebook 時讓動態消息影片預設靜音，仍可按音量鍵或影片喇叭開聲。"
        ),
        "Longer music on photo stories" to Zh(
            "延長照片動態配樂",
            "照片限時動態的歌曲最長播放 30 秒，而非原本的 15 秒。"
        ),
        "Newest reels first" to Zh(
            "最新 Reels 優先",
            "將 Facebook 已載入的 Reels 依發布時間排序；不會額外抓取尚未載入的影片。"
        ),
        "Open comments at full height" to Zh(
            "全高度顯示留言",
            "貼文、影片、Reels 和限時動態的留言以全高度面板開啟，另可設定留言時暫停 Reels。"
        ),
        "Open comments with a gesture" to Zh(
            "透過手勢開啟留言",
            "可使用雙擊或長按開啟 Reels 留言，也可長按動態貼文的圖片或名稱列。"
        ),
        "Pinch to zoom" to Zh(
            "雙指縮放照片及限時動態",
            "透過雙指手勢縮放限時動態或個人檔案照片，可另行設定維持縮放。"
        ),
        "Post action buttons" to Zh(
            "自訂貼文操作按鈕",
            "可在貼文加入儲存與下載按鈕，或個別隱藏讚、留言、分享及傳送。"
        ),
        "Show full post text" to Zh(
            "顯示完整貼文內容",
            "完整顯示貼文與 Reels 說明，點按文字可收合。可為 Reels 說明、Reels 或限時動態名稱，以及動態影片上疊加的名稱加上深色底框。長名稱可換行，貼文也可使用一般字型與大小。預設關閉。"
        ),
        "Tap shows the controls" to Zh(
            "點一下顯示播放控制",
            "在播放中的 Reels 點一下顯示控制列，不會因此暫停；中央播放鍵仍可暫停。"
        ),
        "Custom launcher icon" to Zh(
            "自訂啟動器圖示",
            "可將 Messenger 圖示改為黑底白色或白底黑色，需在 Manager 專家模式修補時選擇。"
        ),
        "Fix videos that won't send" to Zh(
            "修正影片無法傳送",
            "改善 xHE-AAC 音軌及特定 Samsung 螢幕錄製影片導致的傳送失敗。"
        ),
        "Hide Your story when sharing" to Zh(
            "分享時隱藏「你的限時動態」",
            "從其他應用程式分享到 Messenger 時不顯示「你的限時動態」，降低誤發風險。"
        ),
        "Hide the recent photo card" to Zh(
            "隱藏最近照片提示卡",
            "隱藏聊天輸入欄上方提示分享最新截圖、照片或影片的卡片。"
        ),
        "Hold stories at the end" to Zh(
            "限時動態播放完保留畫面",
            "限時動態結束後停留在原畫面，不會自動切換下一則；可手動點選或滑動。"
        ),
        "Ignore the swipe up for disappearing messages" to Zh(
            "關閉上滑啟用閱後即焚",
            "避免在聊天畫面上滑時意外啟用限時消失訊息；仍可從聊天設定手動調整。"
        ),
        "Mark as read button" to Zh(
            "加入標記已讀按鈕",
            "隱藏已讀回條時，在聊天頂部加入手動標記已讀按鈕，讓你自行決定何時送出 Seen。"
        ),
        "Open your gallery app" to Zh(
            "使用手機相簿選取照片",
            "將聊天中的相簿按鈕連結到系統相簿應用程式，選取後仍可透過 Messenger 傳送。"
        ),
        "Quiet incoming calls" to Zh(
            "來電安靜通知",
            "來電不響鈴、震動或跳出全螢幕，可從通知欄接聽或拒絕。"
        ),
        "Square profile pictures" to Zh(
            "方形個人頭像",
            "將 Messenger 個人頭像顯示成方形或圓角方形，修改後需重新啟動。"
        ),
        "Stop app list and device ID sharing" to Zh(
            "停止上傳應用程式清單與裝置識別碼",
            "限制 Messenger 向伺服器回報裝置上的應用程式清單與裝置識別資料。"
        ),
        "Stop live connection logging" to Zh(
            "停止記錄即時連線",
            "減少 Messenger 即時連線的診斷事件記錄與回傳。"
        ),
        // HushFacebook 0.14.0 formal additions
        "Hide carrier data banners" to Zh(
            "隱藏電信業者數據模式橫幅",
            "隱藏 Facebook Flex 網路的數據模式購買按鈕或紫色免費模式橫幅，釋出更多畫面空間。兩個開關都預設關閉，可從 Hushfacebook 外觀設定個別開啟。"
        ),
        "Skip silent parts" to Zh(
            "略過無聲片段",
            "播放影片、Reels 和限時動態時略過音訊中的安靜片段，縮短講解與教學等待時間。預設關閉，可在 Hushfacebook 播放設定中啟用。"
        ),
        "Upload Stories in HD" to Zh(
            "高畫質上傳限時動態",
            "發布限時動態影片時向 Facebook 要求較高畫質；最終畫質仍由 Facebook 伺服器決定。預設關閉，可在限時動態設定中啟用。"
        ),
        // HushMessenger 0.24.0 formal additions (2026-10-16)
        "Bold and italic text" to Zh(
            "粗體與斜體文字",
            "在選取自己輸入的文字後，可從選單使用粗體或斜體（以 Unicode 字元呈現）。部分螢幕閱讀器可能無法正常朗讀。預設關閉，可在 HushMessenger 控制項中啟用。"
        ),
        "Hide Mark as read" to Zh(
            "隱藏標記為已讀",
            "隱藏長按聊天室時的「標記為已讀」，避免誤觸；「標記為未讀」仍會保留。預設關閉。"
        ),
        "Hide Notifications tab" to Zh(
            "隱藏通知分頁",
            "從底部導覽列隱藏「通知」分頁，重新啟動 Messenger 後生效。預設關閉。"
        ),
        "Hide People tab" to Zh(
            "隱藏用戶分頁",
            "從底部導覽列隱藏「用戶」分頁，重新啟動 Messenger 後生效。預設關閉。"
        ),
        "Pin more chats" to Zh(
            "增加釘選聊天室數量",
            "將聊天室釘選數量上限從 3 個提高至 20 個。此功能仍可能受 Messenger 伺服器限制，預設關閉。"
        ),
        "Stop MQTT logging" to Zh(
            "停止 MQTT 記錄",
            "停止 Messenger 的 MQTT 用戶端傳送健康報告與推播記錄，訊息、通話與上線狀態仍可使用。預設關閉。"
        ),
        "Stop nearby scans" to Zh(
            "阻止附近裝置與網路掃描",
            "阻止 Messenger 讀取附近 Wi-Fi 網路清單、目前連線 Wi-Fi 的識別資訊，以及定期掃描附近 Wi-Fi／藍牙與定位資訊。此功能屬實驗性質，預設關閉。"
        ),
        "Frame step" to Zh(
            "逐格播放",
            "Reels 或影片暫停時，點擊畫面右側前進一格、左側倒退一格，方便精準選擇畫面。預設關閉，可在播放設定中啟用。"
        ),
        "Auto reply" to Zh(
            "自動回覆",
            "依照自訂關鍵字或全部訊息，自動透過 Messenger 通知回覆，包括加密聊天。每個對話最多每五分鐘回覆一次，預設關閉。"
        ),
        "Fix shared videos with xHE-AAC sound" to Zh(
            "修復 xHE-AAC 影片分享",
            "將從其他 App 分享至 Messenger 的 xHE-AAC 音訊轉為一般 AAC，使影片可正常傳送，畫面不會修改。預設關閉。"
        ),
        "Hide ad banners in business chats" to Zh(
            "隱藏商家聊天廣告橫幅",
            "隱藏從商家廣告開啟的聊天內所顯示的廣告橫幅。預設關閉。"
        ),
        "Stop ad attribution uploads" to Zh(
            "阻止廣告歸因資料上傳",
            "停止將手機廣告識別碼及廣告追蹤設定傳送至 Meta 的背景工作，不會變更識別碼本身。預設關閉。"
        ),
        "Stop inbox and ad link logging" to Zh(
            "停止收件匣與廣告連結紀錄",
            "停止回報聊天列表顯示範圍及透過廣告連結開啟對話的來源紀錄。預設關閉。"
        ),
        "Turn off the swipe up for disappearing messages" to Zh(
            "停用上滑啟動消失訊息",
            "聊天時向上滑動不再意外啟用消失訊息計時；仍可從對話設定手動調整。預設關閉。"
        ),
        "Use your own font" to Zh(
            "使用自訂字型",
            "讓 Messenger 文字使用手機字型或自行選擇的 .ttf／.otf 字型。Emoji 不受影響，變更後需重新啟動。預設關閉。"
        ),

        // Morphe universal patches
        "Clone app" to Zh(
            "複製應用程式",
            "變更應用程式套件名稱，讓同一個 App 可同時安裝多份。預設會在套件名稱後加上 .morphe；每份複製版本必須使用不同套件名稱。並非所有 App 都支援，可能造成當機或其他非預期行為。"
        ),
        "Enable Android debugging" to Zh(
            "啟用 Android 偵錯",
            "啟用 Android 開發者偵錯功能。套用此補丁可能讓 App 執行速度變慢。"
        ),
        "Remove link verification" to Zh(
            "移除連結驗證",
            "移除 App 的網頁連結驗證設定，讓支援的連結可改由其他 App 開啟。"
        ),
        "Change installer source" to Zh(
            "變更安裝來源",
            "偽裝安裝來源，讓 App 看起來像是從應用程式商店安裝。"
        ),
        "Override certificate pinning" to Zh(
            "覆寫憑證綁定",
            "覆寫憑證綁定，允許透過 Proxy 檢查網路流量。"
        ),
        "Disable Play Store updates" to Zh(
            "停用 Play 商店更新",
            "將版本代碼設為允許的最大值，避免 Play 商店更新此 App。部分 App 可能出現非預期問題，而且使用 Root Mount 安裝時無效。"
        ),

        "Accent color" to Zh(
            "自訂強調色",
            "自訂 Facebook 的連結、按鈕、開關和選取分頁的強調色；在 Hushfacebook「外觀」中選擇顏色後才會生效。"
        ),
        "Clean up Facebook's chat list" to Zh(
            "精簡 Facebook 聊天列表",
            "隱藏 Facebook 內建聊天室頂端的動態消息與上線中列，以及通知提醒等宣傳橫幅；一般聊天仍會保留。"
        ),
        "Comment sheet options" to Zh(
            "留言區介面選項",
            "自訂留言介面，可停止捲動時長按誤觸心情選單，隱藏 GIF、貼圖、部分按鈕及徽章，展開或收合回覆、篩選留言，以及隱藏全螢幕影片或直播中的留言欄。預設關閉。"
        ),
        "Download any photo" to Zh(
            "儲存任何相片",
            "在 Facebook 相片頁面加入儲存選項，即使原作者關閉下載也會嘗試儲存可取得的最高解析度相片。"
        ),
        "Following feed on Home" to Zh(
            "首頁顯示追蹤內容",
            "讓首頁依較新的順序顯示朋友、社團與追蹤粉絲專頁的貼文，減少演算法排序內容。"
        ),
        "Hide Meta AI comment summaries" to Zh(
            "隱藏 Meta AI 留言摘要",
            "隱藏留言面板上方與貼文下方的 Meta AI 摘要。貼文下方的留言預覽只顯示原留言，不附 Facebook 選出的回覆。預設關閉。"
        ),
        "Hide Meta upsells" to Zh(
            "隱藏 Meta 產品推廣",
            "隱藏 Edits、Threads 跨平台發佈、Meta Verified、虛擬替身貼圖、Meta AI Imagine 和 Forum 等 Meta 產品推廣。可逐項開啟，預設關閉。"
        ),
        "Hide seen posts" to Zh(
            "隱藏已看過的貼文",
            "暫時從動態消息隱藏先前滑過的貼文，可設定 1、3、7 或 30 天；紀錄只保留在手機上。"
        ),
        "Hide tab badges" to Zh(
            "隱藏分頁通知徽章",
            "可隱藏指定分頁上的圓點／計數及 Facebook App 圖示徽章，通知本身仍會正常接收。"
        ),
        "Keep the progress bar" to Zh(
            "保留播放進度條",
            "讓 Reels 進度條保持可見、順暢更新並方便拖曳；全螢幕影片控制列可持續顯示直到再次點按。"
        ),
        "Send chat photos and videos at original quality" to Zh(
            "聊天傳送原始畫質媒體",
            "在 Facebook 內建聊天傳送相片與影片時盡可能保留原始畫質，極大的檔案仍可能被縮小。"
        ),
        "Share sheet items" to Zh(
            "自訂分享選單項目",
            "可隱藏 Facebook 分享面板中不常用的項目，例如 WhatsApp、Meta AI 或複製連結。"
        ),
        "Turn off auto-translation" to Zh(
            "關閉自動翻譯",
            "讓貼文、留言與 Reels 說明以原始語言顯示。「查看翻譯」仍可使用，也可另行隱藏貼文上的翻譯連結。預設關閉。"
        ),
        "Unlock app icons" to Zh(
            "解鎖 App 圖示",
            "可選擇原本限 Facebook Plus 提供的 App 圖示，並從 Facebook 的圖示設定中套用。"
        ),
        "Clone install under another package name" to Zh(
            "使用不同套件名稱複製安裝",
            "以不同套件名稱安裝另一份 Messenger，可與原版共存；部分推播、Meta App 整合與 Root Mount 不支援。"
        ),
        "Custom new-message sound" to Zh(
            "自訂新訊息音效",
            "自選 1 MB 以內的 OGG、MP3、M4A 或 WAV 當作新訊息音效；Android 通知設定的個別音效仍可優先套用。"
        ),
        "Keep a message log" to Zh(
            "保留訊息紀錄",
            "收到訊息通知時把內容加密保留在手機上，即使訊息被收回也可查看；只有產生通知的訊息會記錄。"
        ),
        "Keep emoji search on emoji" to Zh(
            "搜尋時維持 Emoji 模式",
            "開啟表情符號鍵盤時輸入搜尋字詞，維持 Emoji 搜尋而不自動跳到貼圖搜尋。"
        ),
        "Restore old emoji drawer" to Zh(
            "還原舊版 Emoji 面板",
            "關閉 Messenger 新版表情符號面板，恢復先前鍵盤排列；變更後請重新啟動 Messenger。"
        ),
        "Send videos without re-encoding" to Zh(
            "傳送影片免重新編碼",
            "Messenger 支援直接傳送的來源格式可免重新編碼；超過 25 MB、修剪過或不支援的影片仍會壓縮。"
        ),
        "Spoof package version" to Zh(
            "偽裝較高的套件版本",
            "將 Messenger 的版本代碼設為較高值以避免 Play 商店覆蓋更新；日後想還原較低版本可能需要解除安裝並失去本機資料。"
        ),
        "Stop analytics uploads" to Zh(
            "停止分析資料上傳",
            "阻止 Messenger 的部分分析紀錄透過背景服務上傳，裝置端仍可能記錄事件，關閉後可能補傳。"
        ),
        "Use the phone's camera app" to Zh(
            "使用手機原生相機",
            "在 Messenger 聊天中按相機時開啟手機相機 App，拍好的相片會回到聊天編輯器；僅支援相片。"
        ),


        // HushFacebook
        "AMOLED black theme" to Zh(
            "AMOLED 純黑主題",
            "將 Facebook 深色模式的深灰背景改為純黑。請先在 Facebook 開啟深色模式。"
        ),
        "Block ad telemetry" to Zh(
            "封鎖廣告遙測",
            "阻止 Facebook 偵測廣告截圖，以及回報你安裝哪些 App 來進行廣告歸因。"
        ),
        "Block background ad prefetch" to Zh(
            "封鎖背景廣告預載",
            "阻止 Facebook 在背景下載廣告與廣告模型，可節省流量、電量與儲存空間。"
        ),
        "Block background-return feed refresh" to Zh(
            "返回時保留動態消息位置",
            "返回 Facebook 時保留動態消息、粉絲專頁及個人檔案的捲動位置，預設限十分鐘內，可設為不限時間。另可讓返回鍵保留首頁位置，或按返回鍵時直接把 Facebook 移到背景。各選項預設關閉。"
        ),
        "Block promotional notifications" to Zh(
            "封鎖推廣通知",
            "阻擋你選擇的推廣通知類型，例如熱門影片、回顧與生日。各類型都有獨立開關且預設關閉；訊息、交友邀請、留言、提及與登入警示永遠保留。"
        ),
        "Clean up Reels" to Zh(
            "清理 Reels 介面",
            "自訂 Reels 介面，可隱藏追蹤、留言預覽、混搭、範本及推廣內容，也可隱藏按鈕、計數、音訊與標籤。支援保留原音、單次播放、填滿全螢幕、在收藏依序播放、顯示發布時間、自訂文字大小、淡出畫面元素以降低烙印，以及搭配關閉 HDR 亮度改用灰階。預設關閉。"
        ),
        "Default comment order" to Zh(
            "預設留言排序",
            "以 Hushfacebook 設定中選擇的「最相關／最新／所有留言」順序開啟留言，而不是使用 Facebook 自行選擇的排序。"
        ),
        "Disable Audience Network" to Zh(
            "停用 Audience Network",
            "阻止 Facebook 向其他 App 提供廣告。其他 App 可能改顯示自己的廣告或不顯示廣告，獎勵式廣告也可能無法使用。"
        ),
        "Don't send reel watch history" to Zh(
            "不要傳送 Reel 觀看紀錄",
            "停止把你看過的 Reels 清單傳給 Facebook。此資料會用於排序 Reels；已看過的 Reel 可能因此再次出現。"
        ),
        "Download any reel" to Zh(
            "下載任何 Reel",
            "在每個 Reel 旁加入下載按鈕。影片會依你設定的下載畫質儲存，預設為最佳畫質。"
        ),
        "Download any story" to Zh(
            "下載任何限時動態",
            "在任何限時動態選單加入儲存功能，包括含音樂的限時動態。影片會依你設定的下載畫質儲存。"
        ),
        "Download any video" to Zh(
            "下載任何影片",
            "在動態消息與 Watch 的影片選單加入「下載到手機」。影片會依你設定的下載畫質儲存。"
        ),
        "Force dark mode" to Zh(
            "強制深色模式",
            "讓 Facebook 強制保持深色模式，不受 Facebook 自身設定影響，適用於設定中沒有深色模式選項的平板。此功能預設關閉，可在 Hushfacebook「外觀」中開啟，變更後請重新啟動 Facebook。"
        ),
        "Hide AI-detected posts" to Zh(
            "隱藏 AI 偵測內容",
            "移除 Facebook 自行偵測為 AI 產生的貼文、Reels 與 Watch 影片；另有獨立開關可隱藏作者標註為 AI 的貼文、動態消息中的 Meta AI 卡片，以及 Meta AI Studio 角色貼文。Meta AI 卡片開關預設開啟，其餘依上游設定。"
        ),
        "Hide Menu promotions" to Zh(
            "隱藏功能表推廣內容",
            "移除選單的升級推廣、Meta 其他產品與 Muse 卡片。設定、說明和捷徑仍可使用。另可隱藏 Meta AI、捷徑、建立粉絲專頁或說明區，將設定與隱私保持展開，並個別隱藏遊戲、訂單及付款等項目。"
        ),
        "Hide Meta AI in search" to Zh(
            "在搜尋中隱藏 Meta AI",
            "移除搜尋結果中的 Meta AI 回答與提示，並阻止搜尋建議自行開啟 Meta AI。人物、社團、粉絲專頁、貼文與 Meta AI 按鈕仍保留。"
        ),
        "Hide Meta AI questions under posts" to Zh(
            "隱藏貼文下方的 Meta AI 問題",
            "移除 Facebook 加在部分貼文下方的 Meta AI 問題列。貼文本身、連結卡片與按鈕仍會保留。"
        ),
        "Hide the Feeds header" to Zh(
            "隱藏 Feeds 標題列",
            "移除 Feeds 分頁頂端的標題列，以及「全部、最愛、朋友、社團、粉絲專頁」篩選器，讓分頁直接顯示貼文。此開關預設關閉，請在「動態消息」中開啟後重新啟動 Facebook。"
        ),
        "Keep post dates" to Zh(
            "保留貼文日期",
            "保留發佈者名稱下方的貼文日期。新版 Facebook 可能在貼文顯示後把該行換成輪替資訊，部分手機甚至會變成空白；開啟後日期會保持不變。"
        ),
        "Hide Reels in the feed" to Zh(
            "隱藏動態消息中的 Reels",
            "移除動態消息貼文之間與末尾加入的 Reels。好友直接發布的 Reel 仍會保留。"
        ),
        "Hide Stories tray" to Zh(
            "隱藏限時動態列",
            "移除動態消息頂端的限時動態列，包括「建立限時動態」。"
        ),
        "Hide posts by words" to Zh(
            "依指定文字隱藏貼文",
            "隱藏文字中包含你指定單字或片語的動態消息貼文；若同時包含保留清單中的文字則保留。你的文字清單不會傳送出去。"
        ),
        "Hide sponsored Marketplace listings" to Zh(
            "隱藏 Marketplace 贊助刊登",
            "移除 Marketplace 動態與搜尋結果中的廣告及加強曝光刊登。也可輸入包含、排除關鍵字或地點條件，用進階篩選按鈕編寫條件，或隱藏整個 Marketplace 動態。額外選項預設關閉。"
        ),
        "Hide sponsored posts" to Zh(
            "隱藏贊助貼文",
            "移除動態消息中的贊助與推廣貼文，不留下空白間隔。"
        ),
        "Hide sponsored profile posts" to Zh(
            "隱藏個人檔案贊助貼文",
            "移除個人檔案或粉絲專頁貼文之間的廣告，原本貼文仍會保留。"
        ),
        "Hide sponsored reels" to Zh(
            "隱藏贊助 Reels",
            "移除 Reels 與 Watch 中的廣告，包括覆蓋在 Reel 上的商品橫幅與影片內廣告。"
        ),
        "Hide sponsored search results" to Zh(
            "隱藏贊助搜尋結果",
            "移除 Facebook 搜尋結果中的贊助貼文與廣告卡片，真正的搜尋結果仍會保留。"
        ),
        "Hide sponsored stories" to Zh(
            "隱藏贊助限時動態",
            "移除限時動態檢視器中的廣告卡片，滑動時只顯示使用者發布的限時動態。"
        ),
        "Hide suggested and promoted posts" to Zh(
            "隱藏建議與推廣內容",
            "移除 Facebook 加入動態消息中的非廣告推薦，例如「為你推薦」、「你可能認識的人」、建議社團、建議限時動態、粉絲專頁推薦、自家推廣與問卷；各類型都有獨立開關。"
        ),
        "Hide suggested stories" to Zh(
            "隱藏建議限時動態",
            "隱藏未追蹤的帳號與粉絲專頁的建議限時動態，以及從聯絡人尋找好友的卡片。也可隱藏建立動態、已追蹤專頁、認識的人或已看過的動態，只顯示已看過的動態，或把它們移到最後。搭配圓形限時動態列可在首頁把已看過的動態顯示為灰色。"
        ),
        "Hide the Get Messenger card" to Zh(
            "隱藏「取得 Messenger」卡片",
            "安裝 Messenger 後隱藏聊天室頂端的「取得 Messenger App」卡片。重新簽章 Facebook 也能正確辨識 Messenger；另提供可選開關，讓 Facebook 聊天室直接跳轉到已安裝的 Messenger。"
        ),
        "Hushfacebook in the Menu" to Zh(
            "在功能表加入 Hushfacebook",
            "在 Facebook「設定和隱私」底部加入 Hushfacebook 設定入口；啟用「已儲存」捷徑時，會在其上方一併加入「已儲存」列。長按 Facebook 標誌與啟動器捷徑仍可開啟設定。"
        ),
        "Hushfacebook settings" to Zh(
            "Hushfacebook 設定",
            "在 Facebook 加入 HushFacebook 設定，可切換功能、暫停與備份。長按首頁標誌、其他分頁標題或桌面圖示即可開啟設定。修補時也能自訂應用程式名稱、圖示樣式、圖片、背景與通知圖示。其他修補依賴此項。"
        ),
        "Install beside Meta's apps" to Zh(
            "與 Meta App 共存",
            "讓官方 Messenger、Facebook Lite、Business Suite 與 Workplace 可與重新簽章的 Facebook 同時安裝。此補丁會重新命名 Facebook 共用的兩個簽章權限。Root Mount 不需要此補丁。"
        ),
        "Marketplace only" to Zh(
            "僅保留 Marketplace",
            "分頁列只保留 Marketplace、通知與個人檔案／功能表，並直接從 Marketplace 啟動 Facebook。通知與連結仍會開啟原本目的地。"
        ),
        "Material You theme" to Zh(
            "Material You 主題",
            "Android 12 以上讓 Facebook 深色模式使用桌布配色；Android 11 使用固定藍色調。淺色模式不變。請先開啟 Facebook 深色模式。"
        ),
        "Open links in external browser" to Zh(
            "使用外部瀏覽器開啟連結",
            "用預設瀏覽器開啟網頁連結，而不是 Facebook 內建瀏覽器，並移除 Facebook 點擊追蹤與 fbclid。Facebook 自己的頁面仍在 App 內開啟。"
        ),
        "Open on a chosen tab" to Zh(
            "從指定分頁開啟",
            "從 Facebook 圖示啟動時開啟你在 Hushfacebook 設定中選擇的分頁，預設為 Marketplace。通知與連結仍會開啟原本目的地。"
        ),
        "Restore screens on re-signed builds" to Zh(
            "修復重新簽章版本畫面",
            "讓重新簽章版本中的個人檔案與部分設定頁面恢復正常開啟。Root Mount 不需要此補丁。"
        ),
        "Resume long videos" to Zh(
            "續播長影片",
            "超過兩分鐘的影片會在動態消息或全螢幕播放器從上次離開的位置繼續；短 Reels、直播與廣告仍照原本方式開始。此開關預設關閉。"
        ),
        "Sanitize sharing links" to Zh(
            "清除分享連結追蹤",
            "移除分享或複製連結中的 mibextid 等 Facebook 追蹤參數，連結本身指向的貼文或 Reel 不變。"
        ),
        "Stop Story auto-advance" to Zh(
            "停止限時動態自動切換",
            "讓每則限時動態停留在畫面，直到你點擊或滑動。關閉開關即可恢復 Facebook 原本的自動切換時間。"
        ),
        "Stop update prompts" to Zh(
            "停止更新提示",
            "停止重新簽章版本中的 Facebook 更新提示、Meta App Manager 更新推廣及要求檢查更新的推播，也移除針對舊版本的聊天升級推廣。"
        ),
        "Start on x86 devices" to Zh(
            "支援 x86 裝置啟動",
            "避免 Facebook 在透過轉譯執行 ARM 程式碼的 x86 裝置（例如模擬器或 x86 Chromebook）啟動時當機或卡住，方法是略過會出問題的啟動步驟。ARM 手機與平板維持原本啟動流程。"
        ),
        "Tab bar at the bottom" to Zh(
            "分頁列置底",
            "可將分頁列移到頂部或底部，調整捲動時是否固定，讓大螢幕使用手機版配置或置中動態消息。也可設定頂部列的純色與漸層、首頁背景圖片、透明導覽列、狀態列和 Reels 分頁外觀，或自訂長按分頁及 Messenger 圖示的顯示。預設關閉，重新啟動 Facebook 後生效。"
        ),
        "Tag suggestions only after @" to Zh(
            "只有輸入 @ 後才顯示標註建議",
            "在貼文與留言輸入一般文字時不再自動推薦標註對象；輸入 @ 仍會顯示建議清單。相片標註與文字內容不受影響。"
        ),
        "Tap to play" to Zh(
            "點擊播放",
            "影片、Reels、限時動態與音樂會等待你點擊後才播放。開啟時 Facebook 的自動播放設定會顯示為關閉。"
        ),
        "Use the phone's emoji" to Zh(
            "使用手機 Emoji",
            "使用手機系統 Emoji 字型取代 Meta Emoji，貼文、留言與聊天會更接近鍵盤顯示；表情回應與貼圖不變。變更後需重新啟動 Facebook。"
        ),
        "Use the system font" to Zh(
            "使用系統字型",
            "使用手機系統字型取代 Meta 的 Optimistic 字型，或使用 Hushfacebook 設定中選擇的 TrueType／OpenType 字型。圖示、Emoji 與限時動態文字不受影響。"
        ),


        "Default playback quality" to Zh(
            "預設播放畫質",
            "依 Hushfacebook 設定中選擇的畫質播放影片、Reels 與影片限時動態，例如節省數據或最高 720p，而不是每次交給 Facebook 自動決定。若在單一影片自己的選單另外選擇畫質，該影片仍以你的選擇為準。"
        ),
        "Hide affiliate product links" to Zh(
            "隱藏聯盟商品連結",
            "移除 Reels、動態貼文與留言面板中的聯盟商店商品卡片；「可獲得佣金」標示仍會保留。"
        ),
        "Hide post prompts" to Zh(
            "隱藏貼文提示",
            "移除 Facebook 加在部分貼文上的提示列，例如「你對這則貼文有興趣嗎？」、「少顯示這類內容」、最近留言者，以及追蹤或聊天建議；不留下空白，貼文本身仍會保留。"
        ),
        "Hide reel interest prompts" to Zh(
            "隱藏 Reel 興趣提示",
            "移除 Reels 上的「你對這則 Reel 有興趣嗎？」提示；Reel 仍照常播放。"
        ),
        "Hide the Reels tab" to Zh(
            "隱藏 Reels 分頁",
            "從分頁列移除 Reels（部分帳號顯示為影片）分頁，也移除 Facebook 圖示長按選單中的 Reels 捷徑。Reel 連結與動態消息中的 Reels 仍可開啟；Facebook 自己的分頁隱藏設定仍有效，變更此開關後需重新啟動 Facebook。"
        ),
        "Hide the Reels tab dot" to Zh(
            "隱藏 Reels 分頁提示點",
            "移除 Reels（部分帳號顯示為影片）分頁上的新項目提示點與數量；其他分頁的提示不受影響。"
        ),
        "Hold a reel for 2x" to Zh(
            "長按 Reel 以 2 倍速播放",
            "長按 Reel 時以 2 倍速播放，放開後恢復。長按操作會取代 Facebook 原本的長按選單，但 Reel 的「更多」按鈕仍可開啟該選單。"
        ),
        "Keep the reel speed" to Zh(
            "保留 Reel 播放速度",
            "你在 Reel 選單中選擇的播放速度會沿用到後續 Reels，直到選擇其他速度或重新啟動 Facebook。"
        ),
        "Open Messenger from the top bar" to Zh(
            "從頂部列開啟 Messenger",
            "Facebook 頂部的 Messenger 圖示可在兩種路徑間切換：開啟此選項時直接開啟 Messenger App；關閉時由 Nivqo 明確開啟 Facebook 內建聊天，略過 Meta 的 Messenger 跳轉詢問。長按圖示仍保留 Facebook 原本行為。此開關預設關閉。"
        ),
        "Turn off double tap to like" to Zh(
            "關閉雙擊按讚",
            "雙擊 Reel 或影片時不再按讚，也不會顯示愛心。單擊仍可播放或暫停，「讚」按鈕仍可正常使用。"
        ),
        "View stories anonymously" to Zh(
            "匿名觀看限時動態",
            "不把你看過哪些限時動態回報給 Facebook，因此不會出現在觀看者名單中。若回覆或傳送表情回應仍會顯示你的身分，而且看過的限時動態仍會保留未觀看外框。"
        ),

        "Block Instant Games ads" to Zh(
            "阻擋 Instant Games 廣告",
            "阻止 Facebook 內的 Instant Games 載入全螢幕、獎勵式或橫幅廣告。遊戲要求廣告時會收到沒有廣告可顯示的回應，因此獎勵式廣告也不會提供獎勵。"
        ),
        "Block screenshot detection" to Zh(
            "阻擋截圖偵測",
            "阻止 Facebook 偵測截圖與螢幕錄影，包括動態消息、Reels、聊天、遊戲、Marketplace 與廣告畫面。選取補丁後開關預設開啟，位於「隱私」。"
        ),
        "Hide tabs" to Zh(
            "隱藏分頁",
            "可分別隱藏 Feeds、朋友、Marketplace、社團、遊戲與活動分頁；頁面仍可從功能表開啟。各開關預設關閉，重新啟動 Facebook 後套用。"
        ),
        "Hold back analytics uploads" to Zh(
            "阻止分析資料上傳",
            "阻止 Facebook 在背景傳送使用報告和執行裝置上的學習工作。另可阻止為分享建議而掃描並上傳相簿照片及相關資訊，或停止長時間佔用動作感應器。各選項預設關閉，重新啟動 Facebook 後生效。"
        ),
        "Picture-in-picture" to Zh(
            "子母畫面",
            "播放 Reels 時離開 Facebook，可透過 Facebook 原生子母畫面繼續在小視窗播放。需要 Android 12 以上；選取補丁後開關預設開啟。"
        ),
        "Show View profile on Marketplace sellers" to Zh(
            "Marketplace 賣家顯示「查看個人檔案」",
            "讓每個 Marketplace 賣家頁面都顯示 Facebook 原生的「查看個人檔案」按鈕，可開啟賣家的普通 Facebook 個人檔案；原本只有部分帳號會看到。"
        ),
        "Turn off HDR brightness" to Zh(
            "關閉 HDR 自動增亮",
            "避免 Facebook 播放 HDR 影片或照片時把螢幕亮度自動拉高，解析度維持不變。選取補丁後開關預設開啟，位於「播放」。"
        ),
        "Turn off haptics" to Zh(
            "關閉觸覺回饋",
            "關閉 Facebook 自己在點按與手勢時產生的短震動；鍵盤、手機系統觸覺回饋與來電震動不受影響。選取補丁後開關預設開啟。"
        ),
        "Turn off screen transitions" to Zh(
            "關閉畫面轉場",
            "讓 Facebook 分頁、功能表與覆蓋畫面直接顯示或關閉，不再使用滑入／滑出轉場；左右滑動分頁與頁面內動畫仍保留。選取補丁後開關預設開啟。"
        ),

        // HushMessenger
        "Allow chat bubbles" to Zh(
            "允許聊天泡泡",
            "提供原始模式、Chat Heads 與原生泡泡三種模式。原生泡泡需要 Android 11 以上、帳號支援與通知權限。長按主畫面的 Messenger 圖示 → Patch controls 可設定。預設關閉。"
        ),
        "Hide joined community chats" to Zh(
            "隱藏已加入的社群聊天",
            "從主要收件匣隱藏已加入的社群聊天；搜尋與社群資料夾仍保留，訊息傳遞與未讀計數不受影響。下次重新顯示收件匣時套用。長按主畫面的 Messenger 圖示 → Patch controls 可設定。預設關閉。"
        ),
        "Hide AI sticker tools" to Zh(
            "隱藏 AI 貼圖工具",
            "隱藏 AI 貼圖的「產生」按鈕、產生貼圖分頁與 AI 貼圖建議。長按主畫面的 Messenger 圖示 → Patch controls 可設定。預設關閉。"
        ),
        "Hide Chat Moments" to Zh(
            "隱藏 Chat Moments",
            "隱藏功能表中的 Chat Moments 項目。長按主畫面的 Messenger 圖示 → Patch controls 可設定。預設關閉。"
        ),
        "Hide Facebook shortcuts" to Zh(
            "隱藏 Facebook 捷徑",
            "隱藏 Facebook 工具列、個人檔案與分享捷徑，以及「選單」分頁中的「Also from Meta」區段。長按主畫面的 Messenger 圖示 → Patch controls 可設定。預設關閉。"
        ),
        "Hide Meta AI buttons" to Zh(
            "隱藏 Meta AI 按鈕",
            "隱藏浮動按鈕、工具列按鈕與 AI 功能表項目；搜尋仍可使用。長按主畫面的 Messenger 圖示 → Patch controls 可設定。預設關閉。"
        ),
        "Hide People You May Know" to Zh(
            "隱藏「你可能認識的人」",
            "隱藏聊天、搜尋、限時動態，以及「聯絡人」與通知分頁中的好友建議。長按主畫面的 Messenger 圖示 → Patch controls 可設定。預設關閉。"
        ),
        "Hide Reels badge" to Zh(
            "隱藏 Reels 徽章",
            "隱藏 Reels 通知徽章。長按主畫面的 Messenger 圖示 → Patch controls 可設定。預設關閉。"
        ),
        "Hide avatar stickers" to Zh(
            "隱藏虛擬替身貼圖",
            "隱藏貼圖鍵盤中的虛擬替身分頁。長按主畫面的 Messenger 圖示 → Patch controls 可設定。預設關閉。"
        ),
        "Hide business reply suggestions" to Zh(
            "隱藏商家回覆建議",
            "隱藏商家對話中的建議回覆。長按主畫面的 Messenger 圖示 → Patch controls 可設定。預設關閉。"
        ),
        "Hide business typing suggestions" to Zh(
            "隱藏商家輸入建議",
            "輸入文字時隱藏商家相關建議。長按主畫面的 Messenger 圖示 → Patch controls 可設定。預設關閉。"
        ),
        "Hide chat promotions" to Zh(
            "隱藏聊天推廣",
            "隱藏對話中的 Messenger 快速推廣橫幅。長按主畫面的 Messenger 圖示 → Patch controls 可設定。預設關閉。"
        ),
        "Hide event prompts" to Zh(
            "隱藏活動提示",
            "隱藏聊天中的活動快速推廣提示。長按主畫面的 Messenger 圖示 → Patch controls 可設定。預設關閉。"
        ),
        "Hide friend request cards" to Zh(
            "隱藏交友邀請卡片",
            "隱藏收件匣中的交友邀請卡片。長按主畫面的 Messenger 圖示 → Patch controls 可設定。預設關閉。"
        ),
        "Hide growth prompts" to Zh(
            "隱藏成長推廣提示",
            "隱藏收件匣中鼓勵加入更多聯絡人的推廣單元，也隱藏便利貼中的提示面板（例如「公開我的便利貼」）與看完他人限時動態後的「分享你自己的限時動態」卡片。長按主畫面的 Messenger 圖示 → Patch controls 可設定。預設關閉。"
        ),
        "Hide inbox ads" to Zh(
            "隱藏收件匣廣告",
            "過濾收件匣中的廣告項目。仍需要有實際廣告帳號進一步驗證即時移除效果。長按主畫面的 Messenger 圖示 → Patch controls 可設定。預設關閉。"
        ),
        "Hide inbox promotions" to Zh(
            "隱藏收件匣推廣",
            "隱藏聊天列表中的 Messenger 快速推廣橫幅。長按主畫面的 Messenger 圖示 → Patch controls 可設定。預設關閉。"
        ),
        "Hide inbox tabs" to Zh(
            "隱藏收件匣分頁",
            "隱藏首頁與頻道子分頁。長按主畫面的 Messenger 圖示 → Patch controls 可設定。預設關閉。"
        ),
        "Hide stories and notes" to Zh(
            "隱藏限時動態與便利貼",
            "隱藏聊天上方的橫向限時動態／便利貼列。長按主畫面的 Messenger 圖示 → Patch controls 可設定。預設關閉。"
        ),
        "Hide typing indicator" to Zh(
            "隱藏輸入中狀態",
            "停止傳送你的「正在輸入」狀態，包括端對端加密聊天。長按主畫面的 Messenger 圖示 → Patch controls 可設定。預設關閉。"
        ),
        "Install beside Meta apps" to Zh(
            "與 Meta App 共存",
            "在已驗證的 Messenger 580 build 中重新命名兩個共用簽章權限。作者目前標示：S25 的簽署版本曾出現聊天無法開啟，使用前請保留可復原方式。"
        ),
        "Open web links externally" to Zh(
            "使用外部瀏覽器開啟網頁連結",
            "HTTP 與 HTTPS 連結使用 Messenger 原生的外部瀏覽器分支。長按主畫面的 Messenger 圖示 → Patch controls 可設定。預設關閉。"
        ),

        "Allow screenshots" to Zh(
            "允許截圖",
            "讓 Facebook 原本禁止截圖或螢幕錄影的頁面也能正常出現在截圖、錄影與最近使用的 App 畫面中。選取補丁後開關預設開啟，位於「隱私」。"
        ),
        "Hide Meta AI" to Zh(
            "隱藏 Meta AI",
            "隱藏 Meta AI 浮動按鈕、工具列按鈕、Meta AI 分頁、選單項目與搜尋 AI。長按主畫面的 Messenger 圖示 → Patch controls 可設定。預設關閉。"
        ),
        "Hide read receipts" to Zh(
            "隱藏已讀回條",
            "停止傳送你的已讀回條。已開啟的端對端加密聊天在此手機上可能維持未讀；回覆訊息或關閉此功能可能會通知對方。群組聊天支援尚未驗證。長按主畫面的 Messenger 圖示 → Patch controls 可設定。預設關閉。"
        ),
        "Keep unsent messages" to Zh(
            "保留已收回訊息",
            "在已驗證的舊式收回訊息路徑保留被收回的訊息。不支援端對端加密聊天，群組聊天支援尚未驗證；活動紀錄代表攔截到舊式收回事件，不代表該聊天一定受支援。啟用時你自己的收回功能可能受限。長按主畫面的 Messenger 圖示 → Patch controls 可設定。預設關閉。"
        ),
        "Open settings from menu" to Zh(
            "從選單開啟設定",
            "在 Messenger 的「選單」分頁與側邊選單加入 HushMessenger 設定入口。此補丁固定啟用。"
        ),
        "Save any story" to Zh(
            "儲存任何限時動態",
            "在其他人的限時動態「更多」選單加入「儲存」。相片或影片會使用 Messenger 原本儲存自己限時動態的方式存到手機。長按主畫面的 Messenger 圖示 → Patch controls 可設定。預設關閉。"
        ),
        "Send photos at original quality" to Zh(
            "以原始畫質傳送照片",
            "開啟 HD 時，直接傳送 JPEG 照片本身的影像資料，不使用重新編碼的副本；位置、相機資訊等中繼資料會移除，只保留旋轉標記。影片與超過 20 MB 的照片仍會壓縮。長按主畫面的 Messenger 圖示 → Patch controls 可設定。預設關閉。"
        ),
        "Slide chats in and out" to Zh(
            "聊天滑入滑出動畫",
            "從聊天列表或搜尋開啟聊天時，讓聊天畫面從側邊滑入；返回時滑出，底下畫面保持不動。Chat Heads 與泡泡保留自己的動畫。長按主畫面的 Messenger 圖示 → Patch controls 可設定。預設關閉。"
        ),
        "Use system emoji" to Zh(
            "使用系統 Emoji",
            "使用手機自己的 Emoji 字型，而不是 Messenger 內建字型。長按主畫面的 Messenger 圖示 → Patch controls 可設定。預設關閉。"
        ),
    )

    private val facebookZhDescriptions = mapOf(
        "Hide read receipts" to "在 Facebook 內建聊天隱藏已讀狀態；回覆訊息仍可能讓對方知道你已讀。",
        "Hide typing indicator" to "在 Facebook 內建聊天與留言框隱藏正在輸入的狀態，訊息與留言仍正常傳送。",
    )

    private val messengerZhDescriptions = mapOf(
        "Unlock app icons" to "解鎖 Messenger 的所有 App 圖示選項，不需要訂閱。是否提供圖示選項仍取決於 Meta 對帳號的開放情況。",
        "Allow screenshots" to
            "允許截取受保護的聊天媒體，包括僅限查看一次的媒體與 Quicksnap，並停止截圖通知；不會新增重新播放或儲存功能。長按主畫面的 Messenger 圖示 → Patch controls 可設定。預設關閉。",
        "Material You theme" to
            "Android 12 以上讓 Messenger 深色模式使用桌布配色；Android 11 使用固定藍色調。淺色模式不變。請先在 Messenger 開啟深色模式。",
        "View stories anonymously" to
            "開啟其他人的限時動態時，不會把你加入對方的觀看名單；在你這一端仍會標記為已看。長按主畫面的 Messenger 圖示 → Patch controls 可設定。預設關閉。",
    )

    private const val MESSENGER_COMBINED_PREFIX = "Messenger · "

    fun name(original: String): String {
        if (!isTraditionalChinese()) return original
        if (original.startsWith(MESSENGER_COMBINED_PREFIX)) {
            val plainName = original.removePrefix(MESSENGER_COMBINED_PREFIX)
            return "Messenger・" + (zh[plainName]?.name ?: plainName)
        }
        return zh[original]?.name ?: original
    }

    fun description(name: String, original: String?): String? {
        if (!isTraditionalChinese()) return original
        if (name.startsWith(MESSENGER_COMBINED_PREFIX)) {
            val plainName = name.removePrefix(MESSENGER_COMBINED_PREFIX)
            return messengerZhDescriptions[plainName] ?: zh[plainName]?.description ?: original
        }
        if (isMessengerVariant(name, original)) {
            return messengerZhDescriptions[name] ?: zh[name]?.description ?: original
        }
        if (isFacebookVariant(name, original)) {
            return facebookZhDescriptions[name] ?: zh[name]?.description ?: original
        }
        return zh[name]?.description ?: original
    }

    private fun isFacebookVariant(name: String, original: String?): Boolean =
        name in facebookZhDescriptions && original?.contains("Facebook", ignoreCase = true) == true

    private fun isMessengerVariant(name: String, original: String?): Boolean = when (name) {
        "Unlock app icons" -> original?.contains("Messenger", ignoreCase = true) == true
        "Allow screenshots" -> original?.contains("protected chat media", ignoreCase = true) == true ||
            original?.contains("Quicksnap", ignoreCase = true) == true
        "Material You theme" -> original?.contains("Messenger", ignoreCase = true) == true
        "View stories anonymously" ->
            original?.contains("marked as seen on your side", ignoreCase = true) == true
        else -> false
    }

    fun category(original: String?): String? =
        if (isTraditionalChinese() && original != null) categories[original] ?: original else original

    /** True when [text] is one of Nivqo's already-localized Traditional Chinese descriptions. */
    fun isPrelocalized(text: String): Boolean =
        isTraditionalChinese() && (
            zh.values.any { it.description == text } ||
            messengerZhDescriptions.values.any { it == text } ||
            facebookZhDescriptions.values.any { it == text }
        )

    private fun isTraditionalChinese(): Boolean {
        val selected = AppLocale.selected.value
        val locale = AppLocale.toLocale(selected) ?: Locale.getDefault()
        if (!locale.language.equals("zh", ignoreCase = true)) return false
        val script = locale.script
        val country = locale.country
        return script.equals("Hant", ignoreCase = true) ||
            country.equals("TW", ignoreCase = true) ||
            country.equals("HK", ignoreCase = true) ||
            country.equals("MO", ignoreCase = true)
    }
}
