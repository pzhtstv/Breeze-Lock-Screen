<p align="center">
  <img src="app/src/main/res/drawable-nodpi/qingfeng_lock.png" alt="Breeze Lock Screen 3D icon" width="112">
  <br>
  <strong><a href="https://github.com/pzhtstv/Breeze-Lock-Screen/releases/latest/download/Breeze-Lock-Screen.apk">Download the latest signed APK</a></strong> · <a href="https://github.com/pzhtstv/Breeze-Lock-Screen/releases/latest">Latest release</a>
</p>

<p align="center"><a href="README.md">简体中文</a> · English</p>

# Breeze Lock Screen · 清风锁屏

Breeze Lock Screen is a one-tap screen locker for Android. After you enable its accessibility service, tap the app icon or add the 3D lock widget to your home screen and tap it to lock your phone.

## Download

Requires Android 9.0 or later. You can install this APK over an earlier version signed by this project without uninstalling it.

Version 1.0.0.6 hides the app from Recents by default to prevent accidental swipes. The accessibility service runs in a separate process. If the service is unavailable when you tap **Lock screen**, the app immediately shows how to restore it. [View the v1.0.0.6 release notes](https://github.com/pzhtstv/Breeze-Lock-Screen/releases/tag/v1.0.0.6)

## Install and enable the accessibility service

1. Download and install the APK. If Android blocks installation from that source, follow the system prompt to allow the browser or file manager you used to open the APK to install it.
2. Open **Breeze Lock Screen** (shown as **清风锁屏** on your device) and tap **Accessibility Settings** on the main screen.
3. Find **清风锁屏 - Accessibility Service** in the system accessibility settings. Some devices list it under **Downloaded apps** or **Installed services**. If ColorOS restricts access, follow these steps.
   1. In **Accessibility**, go to **More → Downloaded apps** and tap **清风锁屏** to trigger the restricted settings prompt.
   2. Open **Settings → Apps → App management**.
   3. Select **清风锁屏**, then tap **Permission management**.
   4. Tap the three-dot menu in the upper-right corner and choose **Allow all restricted settings**.
   5. Go back to **Accessibility → More → Downloaded apps**, and select **清风锁屏 - Accessibility Service**.
4. Turn on the service and tap **Allow** when prompted. Go back to the home screen and tap the app icon to lock your phone. To open the app settings again, touch and hold the app icon and tap **Settings**.

If Android shows a restricted setting message, open the app's **App info** page, tap the menu in the upper-right corner, and choose **Allow restricted settings**. Return to Accessibility Settings and try again. Menu names may vary by Android version. [Android Help](https://support.google.com/android/answer/12623953?hl=en)

## Background activity on ColorOS

1. Touch and hold the app icon, tap **Settings**, and scroll to **Advanced**.
2. Keep **Exclude from the Recents screen** enabled to prevent accidental swipes. Updates preserve your saved choice.
3. Tap **ColorOS background activity → Open app info** and allow background activity under **Battery usage**. If your phone offers **Auto launch**, you can also enable it for this app.

If the accessibility service is enabled but marked as unavailable, turn it off and back on in Accessibility Settings. ColorOS may still stop the service even when background activity is allowed.

## Add the home screen widget

1. Touch and hold an empty area of the home screen and select **Widgets**.
2. Find **清风锁屏**, then drag the **Lock Screen Widget** with the 3D lock icon onto your home screen. On some launchers, tap **Add**.
3. Tap the widget to lock your phone. If an existing widget still displays text after you update the app, remove it and add it again.

## Credits and license

Breeze Lock Screen is based on [Pineapple Lock Screen OSS 3.2.1.1](https://github.com/BLumia/pineapple-lock-screen/tree/3.2.1.1) by Gary Wang (BLumia).

The source code is licensed under the GNU General Public License v3.0 or later. See [LICENSE](LICENSE) for the full terms.

```
Pineapple Lock Screen
Copyright (C) 2022 Gary Wang

Breeze Lock Screen modifications
Copyright (C) 2026 Stephen Peng

This program is free software: you can redistribute it and/or modify it under the terms of the GNU General Public License as published by the Free Software Foundation, either version 3 of the License, or (at your option) any later version.

This program is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the GNU General Public License for more details.

You should have received a copy of the GNU General Public License along with this program. If not, see <https://www.gnu.org/licenses/>.
```
