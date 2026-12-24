<p align="center"><img src=".github/assets/panitube/logo.png" width="220" alt="PaniTube logo — the red liquid-glass play button"></p>

<h1 align="center">PaniTube</h1>

<p align="center">
<a href="https://github.com/himadrijunior/panitube/releases/latest"><img src="https://img.shields.io/github/v/release/himadrijunior/panitube?style=for-the-badge&label=Release&color=0e75b6" alt="Latest PaniTube release"></a>
<a href="LICENSE"><img src="https://img.shields.io/badge/License-GPLv3-e8743b?style=for-the-badge" alt="License: GPLv3"></a>
<a href="https://github.com/himadrijunior/panitube/actions/workflows/build.yml"><img src="https://img.shields.io/github/actions/workflow/status/himadrijunior/panitube/build.yml?style=for-the-badge&label=Build" alt="GitHub Actions build status"></a>
</p>

**PaniTube is an open-source YouTube alternative for Android — a YouTube client with no ads, background playback, and a liquid-glass, iOS-looking interface.**

Watch YouTube videos with no ads, background playback, picture-in-picture, and one-tap downloads up to 4K. PaniTube is free and open source, built in public by [GitHub Actions](https://github.com/himadrijunior/panitube/actions/workflows/build.yml).

> [!IMPORTANT]
> PaniTube is not affiliated with, endorsed by, or connected to [YouTube](https://www.youtube.com) or Google in any way. Use it at your own discretion.

## Download PaniTube

- **Latest release:** [github.com/himadrijunior/panitube/releases/latest](https://github.com/himadrijunior/panitube/releases/latest)
- **Latest build (GitHub Actions):** every push to `main` builds a debug APK — see the [Actions tab](https://github.com/himadrijunior/panitube/actions) and download the `PaniTube-APK` artifact.
- **Most phones:** pick the `arm64-v8a` APK. **Older / 32-bit phones:** `armeabi-v7a`. **Not sure:** the `universal` APK works on all of them.
- **Updating:** every PaniTube APK is signed with the same release key and a rising version code, so a new APK installs over the old one — you never have to delete the app to update it.

<p align="center"><a href="https://github.com/himadrijunior/panitube/releases/latest"><b>⬇ Download the latest PaniTube</b></a></p>

## What PaniTube does

<table>
<tr>
<td width="25%"><img src=".github/assets/panitube/screens/home.jpg" alt="PaniTube Home with autoplay"></td>
<td width="25%"><img src=".github/assets/panitube/screens/youtube_mode.jpg" alt="PaniTube YouTube mode"></td>
<td width="50%">

### Liquid glass, or YouTube mode
Frosted glass on the tab bar, the player and Shorts, lit by a glow that follows your tab. Videos on Home start playing as you scroll. Prefer the familiar look? **YouTube mode** docks a flat bar at the bottom and puts Search up top.

</td>
</tr>
<tr>
<td width="25%"><img src=".github/assets/panitube/screens/compact_player.jpg" alt="PaniTube compact watch page"></td>
<td width="25%"><img src=".github/assets/panitube/screens/most_replayed.jpg" alt="PaniTube most replayed graph"></td>
<td width="50%">

### A player that shows more
The compact watch page puts the actions beside Subscribe and the top comments right under the video. A **Most replayed** graph rises over the seek bar, and seeking shows the real frame.

</td>
</tr>
<tr>
<td width="25%"><img src=".github/assets/panitube/screens/equalizer.jpg" alt="PaniTube equalizer in the player"></td>
<td width="50%">

### An equalizer
The **equalizer** sits in the player menu, with presets or your own bands applied live, original audio and volume up to 200%.

</td>
</tr>
<tr>
<td width="25%"><img src=".github/assets/panitube/screens/channel.jpg" alt="A PaniTube channel page"></td>
<td width="25%"><img src=".github/assets/panitube/screens/posts.jpg" alt="PaniTube community posts"></td>
<td width="50%">

### Channels, posts and live chat
Channel pages with the banner, Subscribe and every tab. Like and reply to **community posts**. On a live stream, **live chat** sits under the video, or beside it in fullscreen, and you can chat as any of your accounts.

</td>
</tr>
<tr>
<td width="25%"><img src=".github/assets/panitube/screens/search.jpg" alt="PaniTube search with filters"></td>
<td width="25%"><img src=".github/assets/panitube/screens/subscriptions.jpg" alt="PaniTube subscriptions"></td>
<td width="50%">

### Search and Subscriptions
YouTube's one-tap chips for Videos, Shorts, Live and Recently uploaded, plus the full filter dialog. Your channels in a row on top of Subscriptions.

</td>
</tr>
<tr>
<td width="25%"><img src=".github/assets/panitube/screens/you.jpg" alt="The PaniTube You page with Downloads"></td>
<td colspan="2">

### Downloads in 4K, smart and automatic
Save videos up to **4K** in any folder you pick. **Smart downloads** remember your quality, so one tap saves. Turn on **auto download** and new uploads from the channels and playlists you choose download on their own.

</td>
</tr>
</table>

### And more

| | |
|---|---|
| 🚫 **No ads, no sponsors** | Ads are gone, and SponsorBlock skips sponsors, intros and "like and subscribe" reminders. |
| 👎 **Dislikes are back** | Return YouTube Dislike shows the real count, and DeArrow swaps clickbait titles and thumbnails. |
| 🎧 **Background play** | Lock the screen or switch apps and it keeps playing, with picture-in-picture for videos and Shorts. |
| 📱 **Shorts done right** | A clean full-screen player with glass like, comment and share buttons. |
| 🎨 **Make it yours** | Theme, light or dark, app icon, glass, Home layout, tabs and the video menu, all on one page. |
| 🌏 **Speaks your language** | English, Español, Polski, Português (Brasil), Română, Русский, 简体中文, 繁體中文 and العربية. |
| 🔐 **Your account** | Sign in with a code, or use it without an account. Cast to your TV. |

## Questions about PaniTube

### What is PaniTube?
PaniTube is a free, open-source YouTube alternative app for Android, made by [Himadri Shekhor Roy](https://github.com/himadrijunior). It plays YouTube videos, Shorts and live streams without the official YouTube app — with no ads, background playback, SponsorBlock, and downloads.

### Is PaniTube a YouTube alternative?
Yes. PaniTube is one of the open-source YouTube alternatives for Android, alongside other YouTube forks and patched YouTube clients. You install PaniTube as its own app; it does not modify YouTube on your phone.

### Is PaniTube open source?
Yes. PaniTube is open source under the GNU General Public License v3.0 (GPL-3.0). The full source code is in this repository — [github.com/himadrijunior/panitube](https://github.com/himadrijunior/panitube) — and every build is made in public by [GitHub Actions](https://github.com/himadrijunior/panitube/actions/workflows/build.yml).

### How do I install the PaniTube APK?
Download the APK from [Releases](https://github.com/himadrijunior/panitube/releases/latest), open the file on your Android phone, allow installs from that source once, and install. No Google Play account is needed. PaniTube needs Android 7.0 (API 24) or newer.

### Does PaniTube look like iOS?
PaniTube has a liquid-glass interface inspired by Apple's Liquid Glass look — frosted glass, soft glows and springy motion — while staying a native Android app. If you prefer the classic look, switch to YouTube mode in the settings.

### Is PaniTube a fork or a patch?
PaniTube is a fork — a full copy of an open-source YouTube client codebase, maintained in its own repository — not a patch applied to the official YouTube app. See [Credits](#credits) for the original project.

### Where can I get help or report a bug?
Open an issue at [github.com/himadrijunior/panitube/issues](https://github.com/himadrijunior/panitube/issues).

## Build PaniTube yourself

```bash
git clone --recursive https://github.com/himadrijunior/panitube.git
cd panitube
./gradlew :mobile:assembleStmobileDebug
# APK: mobile/build/outputs/apk/stmobile/debug/
```

A tagged release build (`v1.0.0` and up) is built by [`.github/workflows/release.yml`](.github/workflows/release.yml) and needs the signing secrets `SIGNING_KEY`, `KEY_STORE_PASSWORD`, `ALIAS` and `KEY_PASSWORD`. Every push to `main` also builds a debug APK in [`.github/workflows/build.yml`](.github/workflows/build.yml) — no secrets needed for the build itself, but the signed update-friendly builds use the release key.

## Keywords

YouTube alternative, YouTube client, YouTube fork, YouTube patch alternative, open-source YouTube app, ad-free YouTube, YouTube without ads, background play YouTube, liquid glass app, iOS-looking Android app, PaniTube APK, free YouTube downloader app, Android open source.

## Credits

- **PaniTube** — made by [Himadri Shekhor Roy](https://github.com/himadrijunior) ([invokeil.cfd](https://invokeil.cfd)) and [Muse](https://www.meta.ai/) (Remy, Meta's Muse personal AI agent). See [CONTRIBUTORS.md](CONTRIBUTORS.md).
- **Based on MeeTube** — PaniTube started as a fork of [MeeTube](https://github.com/yashoncode/meetube) by [yashoncode](https://github.com/yashoncode) (MeeTube 3.6.8), used under the GPL-3.0 license. PaniTube is its own project now, with its own name, icon, README and releases.

## License

PaniTube is licensed under the [GNU General Public License v3.0](LICENSE). See [LICENSE](LICENSE) and [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md).
