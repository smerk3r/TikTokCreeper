# TikTokCreeper

Independent short-video social app project. The Android client is native Kotlin + Jetpack Compose.

## Version
0.1.0 development prototype

## Languages and modules
- **Kotlin** — Android application.
- **Go** — starter HTTP API in `backend/`.
- **TypeScript** — admin-console foundation in `admin/`.
- **Python** — experimental feed ranking in `services/recommendation/`.
- **SQL** — initial relational schema in `database/migrations/`.
- **XML** — Android resources and app translations.

## App translations
Initial Android resource translations are included for English, Russian, Spanish, French, German, Portuguese, Turkish, Hindi, Arabic, Japanese, Korean and Chinese. The current Compose screens still contain some hard-coded text; full runtime localization requires replacing those strings with Android resources.

## Android build
Requires JDK 17, Android SDK Platform 35, and Gradle 8.9.

```bash
gradle assembleDebug
```

APK output: `app/build/outputs/apk/debug/app-debug.apk`.

## Backend development
Run the Go API from `backend/`:

```bash
go run ./cmd/api
```

- `GET /health` — health check.
- `GET /v1/feed` — currently returns an empty feed.

Run ranking tests from `services/recommendation/`:

```bash
python -m unittest
```

## Important status
This is still an early development project, not a production social network. The Android feed currently uses sample entries; real video upload and playback, user accounts, persistent likes/comments/follows, storage, moderation, notifications and secure production APIs are not complete. The Go, TypeScript and Python components are foundations and are not yet wired into the Android app. TikTok's exact internal technology stack is not fully public; this repository uses a practical independent stack rather than claiming to reproduce proprietary systems.
