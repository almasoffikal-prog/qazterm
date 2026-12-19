# QAZTERM Android

Android terminal app with a home-screen circular clock widget.

## User experience

1. Install QAZTERM as a normal, visible Android app.
2. Add the **QAZTERM Clock** widget to the Android home screen.
3. Tap the circular clock to open the terminal.
4. The widget is passive everywhere else. No overlay, background monitoring, accessibility service, or hidden launcher component is used.

Android launchers reserve long-press on widgets for moving or resizing them. Tap the clock ring to launch reliably.

## Build APK

Push to `main` or run the **Build QAZTERM Android APK** workflow manually. The workflow builds a debug APK and uploads it as the `QAZTERM-debug-apk` artifact.

Application ID: `kz.qazterm`
Minimum Android: 6.0 (API 23)
