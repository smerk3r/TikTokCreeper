# TikTokCreeper API

Initial Go HTTP service. Run with `go run ./cmd/api` from this directory.
- `GET /health` — service health.
- `GET /v1/feed` — feed endpoint contract (currently returns an empty list).

This is a development foundation, not a public production API. Authentication, persistent storage, uploads, moderation, rate limiting and deployment configuration still need implementation.
