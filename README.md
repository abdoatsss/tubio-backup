<p align="center">
  <picture>
    <source media="(prefers-color-scheme: dark)" srcset="branding/logo/final/tubio-wordmark-white.svg">
    <img alt="Tubio" src="branding/logo/final/tubio-wordmark-black.svg" width="260">
  </picture>
</p>

<p align="center"><b>A calm, cinematic YouTube client for Android TV.</b></p>

---

Tubio is an Android TV app for watching YouTube that is designed to feel like a premium streaming service rather than a website on a television. It keeps the powerful features of the open-source [SmartTube](https://github.com/yuliskov/SmartTube) project and puts a new, focused interface on top of them.

Tubio is built on SmartTube's infrastructure: its YouTube client libraries ([MediaServiceCore](https://github.com/yuliskov/MediaServiceCore), [SharedModules](https://github.com/yuliskov/SharedModules)), its player engine and most of its features come from SmartTube. Many thanks to [yuliskov](https://github.com/yuliskov) and all SmartTube contributors. Tubio is an independent fork and is not an official SmartTube release.

## What makes Tubio different

- **A home screen that feels like a streaming app.** Full-screen artwork of the video you are looking at, its title and channel on top, and rows of cards floating over the picture.
- **A floating glass tab bar.** Home, Subscriptions, History, Playlists and More, one click away at the top of the screen, with search next to them. The full sidebar is still there when you need it.
- **Only the essentials up front.** Less-used sections (Shorts, Trending, Kids, Sports, Live, Gaming, News, Music, Channels and more) live in a **More** grid instead of crowding the menu.
- **Who's watching?** A profile picker at launch, with a large avatar per signed-in account and a Guest profile.
- **Sign in with your phone.** Scan a QR code (drawn on the TV, never sent to a third-party service) or enter a short code. The QR code only appears when you add a profile.
- **Cast from your phone.** On the same Wi-Fi, Tubio can appear in the YouTube app's cast menu. You can also pair with a TV code. Your phone then works as a remote.
- **A quieter player.** One-line title, a thin progress bar with remaining time, small icons, and compact pop-up menus for subtitles, audio tracks and playback speed.
- **Clean cards.** One-line titles, "Channel · 4d ago" subtitles, no view counts, no badges shouting at you.
- **Fast on modest hardware.** No live blur or heavy effects: the glass look is drawn with cheap gradients. Tubio also prefetches the stream info of the video you are resting on, and starts playback at a quality your connection fills quickly, stepping up to your chosen quality within seconds.

## Install

1. Download the APK for your device from [Releases](https://github.com/abdoatsss/tubio/releases):
   - `armeabi-v7a`: most TV boxes and sticks (32-bit)
   - `arm64-v8a`: newer 64-bit devices
   - `universal`: works everywhere, larger download
2. Install it with your TV's file manager, or over the network with adb:
   ```bash
   adb connect <tv-ip>:5555
   adb install -r Tubio_1.0.2_armeabi-v7a.apk
   ```

Tubio runs on Android TV / Google TV 5.0 (API 21) and newer.

Once installed, Tubio checks GitHub Releases for new versions and offers to update itself (Settings > About).

> Installed 1.0.0? It was signed with a temporary key. Uninstall it once before installing 1.0.1 or later; from then on updates install normally.

## Build and contribute

Requirements: JDK 17 and the Android SDK.

```bash
git clone --recurse-submodules https://github.com/abdoatsss/tubio.git
cd tubio
./gradlew :smarttubetv:assembleDebug
```

- **Debug builds** (`smarttubetv/build/outputs/apk/debug/`) are signed with your own local debug key and use the app ID `app.tubio.debug`, so they install next to the official Tubio instead of replacing it. This is all you need to work on Tubio.
- **Release builds** (`./gradlew :smarttubetv:assembleRelease`) are signed with the private Tubio key when it is available, and with your debug key otherwise. A release build signed with another key can't update an official install.
- **Official releases** are built by GitHub Actions when a maintainer pushes a version tag (`v*`). The signing key lives only in the repository secrets; it is never committed and contributors never need it.
- Every pull request is built by CI, and the debug APK is attached to the run.

If playback fails after unusual builds, run `./gradlew clean` first: the player's generated protocol classes must be rebuilt together.

## Project layout

| Path | What it is |
|---|---|
| `smarttubetv/` | The Android TV app (UI, Tubio design system in `res/values/tubio_*.xml` and `res/drawable/tubio_*`) |
| `common/` | Presenters and app logic (shared with SmartTube) |
| `MediaServiceCore/`, `SharedModules/` | SmartTube's YouTube client libraries (git submodules) |
| `exoplayer-amzn-2.10.6/`, `leanback-1.0.0/`, ... | Vendored third-party libraries, each under its own license |

## Privacy

Tubio has no servers, no accounts of its own, no ads SDK, no analytics and no crash reporting. See [PRIVACY.md](PRIVACY.md).

## License

Tubio is released under the **GNU Affero General Public License v3.0** ([LICENSE](LICENSE)).

Tubio contains code from SmartTube, which is licensed under the MIT License. The original copyright and permission notice is kept in [LICENSE-SMARTTUBE](LICENSE-SMARTTUBE) and applies to those portions. Third-party components keep their own licenses (see the `LICENSE` file in each directory and [NOTICE](NOTICE)).

## Disclaimer

Tubio is an independent, unofficial project. It is not affiliated with, endorsed by or sponsored by Google LLC or YouTube. "YouTube" and "Android TV" are trademarks of Google LLC and are used here only to describe what the app works with.

Tubio does not host, store or distribute any video content. All content is provided by YouTube, and you are responsible for using Tubio in line with YouTube's Terms of Service and the laws of your country.

The software is provided "as is", without warranty of any kind. See the license for details.
