# 上游来源与修改声明 / Attribution & Modification Notice

本项目是 [cinit/TMoe](https://github.com/cinit/TMoe) 的下游维护版本，源码基于上游 `main` 分支改编。

## 上游 / Upstream

- 项目：TMoe
- 上游地址：https://github.com/cinit/TMoe
- 许可证：GPL-3.0
- 版权：Copyright (C) 2021-2022 xenonhydride@gmail.com，以及上游各位贡献者

## 本仓库 / This repository

- 维护者（打包、编译与整理）：**风清欢**（GitHub: [Xihuan520](https://github.com/Xihuan520)）
- 仓库地址：https://github.com/Xihuan520/TPlus

## 本版本相对上游的改动 / Changes in this fork

1. 应用内「关于」页补充作者信息与上游仓库入口，源代码入口指向本仓库。
2. 模块简介（LSPosed 模块列表里显示的那行描述）标注「风清欢编译维护版」。
3. 版本号改为 `1.1` 起始，便于与上游版本区分。
4. README 重写为中文说明，补充完整功能表、构建步骤、签名方式与免责声明。
5. 新增 `.gitattributes`（固定 `gradlew` 为 LF，避免在 Windows 上克隆后 CI 执行失败）。
6. 移除上游依赖私有 Secrets（签名密钥、Telegram Bot）的发布流程，改为通用 GitHub Actions：`.github/workflows/build.yml` 在 push / PR 时自动构建 APK，推送 `v*` tag 时自动创建 Release 并附上 APK。
7. 新增本地一键签名打包脚本 `build-release.ps1`（生成/复用 keystore、编译、签名、输出到 `dist/`）。
8. 多语言补全：简体中文、繁體中文、俄语、西班牙语、阿拉伯语五种语言的字符串资源各补齐到 99 条完整覆盖；并把 `ar` 加入 `resourceConfigurations`（上游白名单里没有阿拉伯语，导致该语言资源在打包时被整段裁掉）。
9. **自 1.3 起改名**：应用名 `TMoe` → **`TPlus`**，包名 `cc.ioctl.tmoe` → **`com.xihuan520.tplus`**（`namespace`、JNI 符号、`xposed_init` 入口、proguard 规则同步调整），设置入口显示为「TPlus 设置」。
10. 更换应用图标：深靛蓝 → 紫罗兰 45° 渐变底 + 白色几何 `T+` 字形，提供各密度 legacy / 圆形 / 自适应图标（`ic_launcher_background.xml` 为渐变 vector）。

除上述改动外，Hook 逻辑与功能实现均来自上游，未作行为修改。

## 许可证 / License

本仓库整体继续遵循 **GPL-3.0**（见 `LICENSE`）。分发本项目的二进制时，必须同时提供对应源码，并保留上述版权与来源声明。

> 一切开发旨在学习交流，请勿用于非法用途。