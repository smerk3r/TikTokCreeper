# TikTokCreeper architecture

This independent project uses a multi-language structure:
- Kotlin — native Android client.
- Go — HTTP API foundation.
- TypeScript — internal admin-console foundation.
- Python — feed-ranking experiment.
- SQL — relational schema and migrations.
- XML — Android resources and translations.

TikTok's complete internal technology stack is not public; this is a practical stack for this project, not a claim to copy TikTok's proprietary implementation.

The backend and ranking service are development foundations, not production-ready. Authentication, authorization, moderation, abuse prevention, privacy controls, persistent storage, observability and security reviews are still required before public deployment.
