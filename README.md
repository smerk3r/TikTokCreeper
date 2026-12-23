# TikTokCreeper

Native Android application prototype built with Kotlin and Jetpack Compose.

## Version
0.1.0

## Included
- Vertical swipe navigation through a sample short-video feed.
- Like and follow buttons (temporary in-memory state).
- Relative timestamps such as "1 сек. назад", "2 мин. назад".
- Bottom navigation and a comments information dialog.
- GitHub Actions workflow that builds and uploads a debug APK.

## Build
Requires JDK 17, Android SDK Platform 35, and Gradle 8.9.

```bash
gradle assembleDebug
```

APK output: `app/build/outputs/apk/debug/app-debug.apk`.

## Current limitations
This is an early UI prototype, not a production social network yet. The feed currently contains sample entries, not uploaded or streamed videos. Real accounts, video upload/playback, comments, likes and follows shared between users require a backend and are not implemented yet. No region-specific blocking is configured; actual worldwide availability will depend on hosting, distribution and applicable local rules.
