<p align="center">
  <img src="app/src/main/res/drawable-nodpi/qingfeng_lock.png" alt="清风锁屏 3D 图标" width="112">
  <br>
  <strong><a href="https://github.com/pzhtstv/Breeze-Lock-Screen/releases/latest/download/Breeze-Lock-Screen.apk">下载最新版已签名 APK</a></strong> · <a href="https://github.com/pzhtstv/Breeze-Lock-Screen/releases/latest">最新发布页</a>
</p>

<p align="center">简体中文 · <a href="README.en.md">English</a></p>

# 清风锁屏 · Breeze Lock Screen

清风锁屏是一款 Android 一键锁屏工具。启用无障碍服务后，轻点桌面上的应用图标即可锁屏。也可以把 3D 锁屏小部件放在桌面上，点一下就锁屏。

## 下载 APK

适用于 Android 9.0 及以上版本。已安装本项目签名版的用户可以直接覆盖安装，无需卸载。

v1.0.0.6 默认隐藏最近任务卡片，减少误划关闭。无障碍服务在独立进程中运行。点击「锁定屏幕」时，如果服务不可用，应用会立即提示如何恢复。[查看 v1.0.0.6 更新说明](https://github.com/pzhtstv/Breeze-Lock-Screen/releases/tag/v1.0.0.6)

## 安装并开启无障碍服务

1. 下载并安装 APK。若系统提示当前来源无权安装应用，按提示允许用于打开 APK 的浏览器或文件管理器安装此应用。
2. 首次打开「清风锁屏」，点击首页上的「无障碍设置」。
3. 在系统无障碍服务列表中找到「清风锁屏 - 无障碍服务」。部分手机会将它放在「已下载的应用」或「已安装的服务」下。在 ColorOS 上，如果系统限制开启服务，可按以下步骤操作。
   1. 在「无障碍」下进入「更多 → 已下载的应用」，点击「清风锁屏」查看授权限制提示。
   2. 打开「设置 → 应用 → 应用管理」。
   3. 选择「清风锁屏」应用，点击「权限管理」。
   4. 点击右上角三个点图标，选择「解除所有授权限制」。
   5. 返回「无障碍 → 更多 → 已下载的应用」，选择「清风锁屏 - 无障碍服务」。
4. 打开服务开关，并在系统弹窗中选择「允许」。返回桌面后，轻点「清风锁屏」应用图标即可锁屏。长按应用图标并选择「设置」，可重新打开设置页。

如果系统在开启服务时提示「受限设置」，进入「设置 → 应用 → 清风锁屏 → 应用信息」，在右上角菜单选择「允许受限设置」，然后返回无障碍设置重试。菜单名称随系统版本而异。 [Android 官方说明](https://support.google.com/android/answer/12623953?hl=zh-Hans)

## ColorOS 后台运行设置

1. 长按桌面上的「清风锁屏」应用图标，选择「设置」，找到「高级」。
2. 建议保持「从最近任务列表中排除」开启。升级时会保留你之前手动保存的选择。
3. 点击「ColorOS 后台运行指南 → 打开应用信息」，在「耗电管理」或「电池用量」中允许后台运行。若系统提供「自启动管理」，也可允许清风锁屏自启动。

如果无障碍开关已开启，但系统显示「无法运行」，请在无障碍设置中关闭清风锁屏服务，再重新开启。后台运行设置无法保证系统始终保留服务。

## 添加桌面小部件

1. 长按桌面空白处，进入桌面编辑模式，选择「小部件」或「桌面插件」。
2. 找到「清风锁屏」，选择显示 3D 锁图标的「锁屏小部件」，将它拖到桌面。部分桌面需要点击「添加」。
3. 轻点桌面上的小部件即可锁屏。如果升级后旧小部件还显示「锁屏」文字，可以移除它，再重新添加。

## 致谢与许可证

清风锁屏基于 Gary Wang（BLumia）开发的 [Pineapple Lock Screen OSS 3.2.1.1](https://github.com/BLumia/pineapple-lock-screen/tree/3.2.1.1)。

项目源码采用 GNU General Public License v3.0 或更新版本。完整条款见 [LICENSE](LICENSE)。

```
Pineapple Lock Screen
Copyright (C) 2022 Gary Wang

Breeze Lock Screen modifications
Copyright (C) 2026 Stephen Peng

This program is free software: you can redistribute it and/or modify it under the terms of the GNU General Public License as published by the Free Software Foundation, either version 3 of the License, or (at your option) any later version.

This program is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the GNU General Public License for more details.

You should have received a copy of the GNU General Public License along with this program. If not, see <https://www.gnu.org/licenses/>.
```
