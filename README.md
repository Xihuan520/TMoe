# TPlus · Telegram 增强 Xposed 模块

<p>
<img alt="build" src="https://github.com/Xihuan520/TPlus/actions/workflows/build.yml/badge.svg">
<img alt="version" src="https://img.shields.io/badge/version-1.3.1-0088cc">
<img alt="minSdk" src="https://img.shields.io/badge/minSdk-24-brightgreen">
<img alt="targetSdk" src="https://img.shields.io/badge/targetSdk-34-blue">
<img alt="abi" src="https://img.shields.io/badge/ABI-arm64--v8a%20%7C%20armeabi--v7a%20%7C%20x86%20%7C%20x86__64-lightgrey">
<img alt="license" src="https://img.shields.io/badge/license-GPL--3.0-yellow">
<img alt="author" src="https://img.shields.io/badge/author-%E9%A3%8E%E6%B8%85%E6%AC%A2-7C5CFF">
</p>

<img src="docs/icon.png" width="120" alt="TPlus 图标" align="right">

一个兼容若干第三方开源 Telegram 客户端的 Xposed 模块：去掉客户端的各种限制，补齐官方版没给的小功能。

模块在 LSPosed 里激活、勾选 Telegram 客户端作为作用域后，客户端的**设置**页会出现「TPlus 设置」入口，功能在那里逐项开关。

> **改名说明**：1.3 起应用名从 `TMoe` 改为 **`TPlus`**，包名从 `cc.ioctl.tmoe` 改为 **`com.xihuan520.tplus`**，并换上全新图标。因为包名变了，它会被系统当成一个全新应用——**装 1.3 之前请先卸载旧版 TMoe**，LSPosed 里的作用域和已配好的开关需要重新设置一遍。

> 本仓库是 [cinit/TMoe](https://github.com/cinit/TMoe) 的下游维护版，由**风清欢**编译整理与发布，Hook 逻辑来自上游，详见 [NOTICE.md](NOTICE.md)。

## 下载

到 [Releases](https://github.com/Xihuan520/TPlus/releases) 拿现成的 APK：

| 附件 | 说明 |
| --- | --- |
| `TPlus-v1.3.1.apk` | Release 签名，装完直接用（首次安装需先卸载旧版 TMoe） |

从源码自己构建看下面「快速开始」。

## 安装与激活

1. 手机需要 **root + LSPosed（Zygisk 版）**。这是 Xposed 模块，没有 root 环境装上也只是一个空壳。
2. 若装过旧版 TMoe，先卸载（包名已变，覆盖安装会共存成两个应用）。
3. 安装 APK。**若之前装过别处编译的同包名版本（debug 签名），必须先卸载**，否则签名冲突安装失败。
4. 打开 **LSPosed → 模块**，启用 **TPlus**。
5. 点开 TPlus 的**作用域**，勾选你要增强的 Telegram 客户端。
6. 进系统设置**强行停止**该 Telegram 客户端（不是返回键退出），再重新打开。
7. 客户端里进 **设置 → TPlus 设置**，按需打开开关。改完开关同样要重启客户端生效。

## 功能列表

| 分类 | 功能 | 说明 |
| --- | --- | --- |
| 基础 | 启用调试模式 | 输出 Hook 日志，排查兼容性问题用 |
| 消息 | 反反转发 | 允许转发原本禁止转发的内容 |
| 消息 | 反反复制 | 允许复制/保存原本受限的消息（与反反转发互斥，同时开只生效一个） |
| 消息 | 禁用剧透 | 剧透内容直接按普通文本显示 |
| 消息 | 显示消息 ID | 长按菜单里显示该消息的 ID |
| 消息 | 聊天菜单加「刷新消息」 | 手动触发一次消息重载 |
| 消息 | 询问是否发出指令 | 发送 `/` 开头指令前先确认 |
| 界面 | 隐藏赞助消息 | 频道里的推广消息不显示 |
| 界面 | 隐藏指定用户头像 | 可按用户/群组/频道分别隐藏 |
| 界面 | 隐藏电话号码 | 隐藏资料页里的手机号 |
| 界面 | 禁止频道滑动切换 | 左右滑动不再切到相邻频道 |
| 界面 | 禁止表情回应 | 长按不再弹出 Reaction 面板 |
| 界面 | 禁用问候贴纸 | 私聊不再弹打招呼贴纸 |
| 界面 | 显示频道精确人数 | 关闭「1.2K」这类人数取整 |
| 界面 | 强制显示顶栏模糊选项 | 原本灰掉的模糊开关变为可用 |
| 界面 | 禁用会员贴纸动画 | 会员贴纸静态显示 |
| 界面 | 音量键时保持视频静音 | 调音量不再解除静音 |
| 界面 | 话题群组按消息模式查看 | 默认以 Group 形式打开 Topic |
| 界面 | 隐藏标签面板的会员贴纸包 | 表情面板里不显示会员贴纸 |
| 群组 | 允许非管理员查询群信息 | 非管理员也能看到部分群组统计 |

## 多语言

模块界面跟随客户端/系统语言自动切换，当前已完整覆盖 5 种语言（每种 99 条，全部翻译，无英文残留）：

| 语言 | 资源目录 | 语言标签 |
| --- | --- | --- |
| 简体中文 | `values-zh-rCN` | `zh-CN` |
| 繁體中文 | `values-zh-rTW` | `zh-TW` |
| English | `values`（默认） | `en` |
| Русский | `values-ru` | `ru` |
| Español | `values-es` | `es` |
| العربية | `values-ar` | `ar`（RTL 镜像布局） |

想加一门新语言，两步：

1. 复制 `values/strings.xml` 到 `values-<语言标签>/strings.xml`，把 99 条 `translatable` 字符串全部译掉（`app_name`、`res_inject_success`、`GitHub` 三条是 `translatable="false"`，不要复制）；
2. 在 `app/build.gradle.kts` 的 `resourceConfigurations` 里加上对应标签，否则打包时会被裁掉。

```kotlin
resourceConfigurations += setOf("en", "zh-rCN", "zh-rTW", "ru", "es", "ar", "de")
```

> 阿拉伯语这类 RTL 语言不需要额外改布局：`AndroidManifest` 里已声明 `android:supportsRtl="true"`，系统会自动镜像。

## 兼容的客户端

只支持**基于官方 `TMessagesProj` 且未混淆**的第三方客户端（Nekogram、NekoX 一类），官方原版 Telegram 也可以试。混淆过的客户端包名/类名被改写，Hook 找不到目标，不会生效。

完整支持名单见 [`HookEntry.java`](app/src/main/java/com/xihuan520/tplus/startup/HookEntry.java) 与 [模块作用域](app/src/main/res/values/arrays.xml)。若你的客户端满足条件但不在名单里，往这两处补上包名即可，PR 欢迎。

## 快速开始（自己构建）

环境要求：

- JDK 17
- Android SDK：`platforms;android-35`、`build-tools;35.0.0`、`platform-tools`
- NDK `27.2.12479018`、CMake `3.31.1`（项目带 native 代码，缺了会在 `externalNativeBuild` 阶段失败）

```bash
git clone https://github.com/Xihuan520/TPlus.git
cd TPlus
echo "sdk.dir=/path/to/Android/Sdk" > local.properties   # Windows 写成 sdk.dir=C\:\\Android\\Sdk
./gradlew :app:assembleDebug
```

产物在 `app/build/outputs/apk/debug/app-debug.apk`。

## 打签名包（Release）

仓库根目录提供了 [`build-release.ps1`](build-release.ps1)，Windows 下一行命令完成「生成/复用 keystore → 编译 → 签名 → 输出」：

```powershell
.\build-release.ps1                      # 首次会生成 keystore 并记住密码
.\build-release.ps1 -KeystorePath D:\keys\tmoe.jks -StorePassword 你的密码
```

也可以手动指定环境变量后直接跑 Gradle：`KEYSTORE_PATH`、`KEYSTORE_PASSWORD`、`KEY_ALIAS`、`KEY_PASSWORD`（`app/build.gradle.kts` 里检测到 `KEYSTORE_PATH` 就会启用 release 签名配置）。

> **密钥一定要留好。** 换了签名的包无法覆盖安装，只能卸载重装，模块里已配好的开关和作用域也会一起丢。

## 自动构建（GitHub Actions）

`.github/workflows/build.yml` 已经接好，不需要任何手动操作：

- 推送到 `main` 或提 PR：自动编译 debug + 签名 release 包，产物挂在 Actions 的 `TPlus-apk` artifact 里；
- 推送 `v*` 标签：自动创建 Release，并附上签名好的 APK（优先取 release 包）。

CI 用的签名密钥放在仓库 Secrets 里：`SIGN_KEYSTORE_BASE64`、`SIGN_KEYSTORE_PASSWORD`、`SIGN_KEY_ALIAS`、`SIGN_KEY_PASSWORD`。没配这四个时会自动退回只构建 debug 包。

## 目录结构

```
app/src/main/java/com/xihuan520/tplus/
├── hook/            各功能 Hook 实现（func/ 下按功能一文件）
├── fragment/        模块自身界面（含「关于」页）
├── ui/dsl/          仿 Telegram 风格的设置页 DSL
├── td/              对 Telegram 客户端的反射桥接
├── lifecycle/       宿主进程生命周期接管
└── cpp/             native 层（ELF 符号解析、资源注入）
```

## 已知限制

- 客户端更新后类名/方法签名变化会导致某个 Hook 失效，表现为该开关没效果；开「调试模式」看日志能定位到具体失败点。
- 资源注入依赖 `--allow-reserved-package-id 0x73`，与其它同样改资源表的模块同时作用于同一客户端时可能冲突。
- 只对启动时注入的进程有效，客户端热更新后的新进程需要重新拉起。

## 许可证与致谢

- 本项目遵循 **GPL-3.0**，见 [LICENSE](LICENSE)。分发二进制须同时提供源码。
- 上游：**cinit/TMoe**，Copyright (C) 2021-2022 xenonhydride@gmail.com 及各位贡献者。
- 本仓库维护、编译与发布：**风清欢**（[Xihuan520](https://github.com/Xihuan520)）。
- 依赖与参考：Telegram (`DrKLO/Telegram`)、XposedBridge、smali/dexlib2、MMKV、EzXHelper、AndroidHiddenApiBypass、coolicons，许可证明细见应用内「关于 → 开放源代码许可」。

## 免责声明

一切开发旨在学习交流，请勿用于非法用途。使用本模块造成的账号风险、客户端异常或其他后果由使用者自行承担。