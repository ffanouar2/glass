<p align="center">
  <img src="assets/banner.png" alt="Glass Layer" width="100%">
</p>

# Glass Layer

Brings iOS-style liquid glass to Android. Glass Layer is a root module that turns system UI into live glass: real-time refraction, blur, rim light and reflection over whatever is behind each surface.

This build was adapted by **ANOUAR DEV** on 2026-11-28 from [Glass Layer 1.3.0](https://github.com/Mahmud0808/GlassLayer). It adds Android 14 and 15 installation support, the Android 14 live glass capture callback, and support for the older Quick Settings tile views.

## Surfaces

- **Quick settings**: background, tiles, footer buttons, brightness slider, media player
- **Notifications**: notifications, heads-up, status bar chips, toasts
- **Lockscreen**: notifications, shortcuts, PIN pad
- **Volume**: volume dialog, expanded volume panel
- **Dialogs and menus**: system dialogs, power menu, expand animations
- **Controls**: buttons, switches, sliders (also in Settings and the package installer)
- **System apps**: Settings cards, installer dialogs

Every surface has its own switch, tint and glass style (blur, refraction, reflection, rim, shadow). Changes apply live, no SystemUI restart needed.

## Before you install

- **ROM compatibility:** The original module was tested on PixelOS with Android 17. Individual effects depend on the System UI and system apps in your ROM.
- **Device:** live glass works best on a powerful device (recent mid-range or flagship chip). On older phones, lower the glass frame rate in the app under Performance for smoother results.

## Requirements

- Android 14 or newer
- A powerful device (recent mid-range or flagship chip)
- Root access (Magisk, KernelSU or APatch)
- An Xposed framework with libxposed API 101+ (LSPosed / Vector)

## Install

1. Install the APK and enable Glass Layer in your Xposed manager.
2. Make sure System UI is in scope (Settings and Package installer are optional).
3. Open Glass Layer and grant root access when asked.
4. Restart System UI from the app.

This build uses the app ID `dev.anouar.glasslayer`. If the original module is already installed, disable it in your Xposed manager before enabling this build.

## Credits

- [AndroidLiquidGlass](https://github.com/Kyant0/AndroidLiquidGlass) by Kyant (Apache 2.0)
- [Roboto Flex](https://github.com/googlefonts/roboto-flex) (OFL 1.1)
- The Android robot is reproduced or modified from work created and shared by Google and used according to terms described in the [Creative Commons 3.0 Attribution License](https://creativecommons.org/licenses/by/3.0/).
