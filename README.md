# QAZTERM Android

A transparent Android terminal-style launcher with a home-screen clock-ring widget.

## Interaction
- Install the normal, visible QAZTERM app from its launcher icon.
- Add the **QAZTERM Clock** widget to the Android home screen.
- Tap the clock ring on the widget to open the terminal.
- The app uses a normal Activity only. It does not create overlays, hide itself, monitor other apps, or run a background service.
- Android launchers reserve long-press on widgets for moving/resizing them; therefore the reliable launch action is a tap.

## Build
The GitHub Actions workflow builds a debug APK and uploads it as an artifact on each push to `main`.
