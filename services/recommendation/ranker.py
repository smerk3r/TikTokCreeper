"""Small, deterministic feed-ranking baseline for development.

This is not TikTok's proprietary recommendation algorithm.
"""
from dataclasses import dataclass


@dataclass(frozen=True)
class Candidate:
    video_id: str
    freshness_hours: float
    likes: int
    views: int
    followed_creator: bool = False


def score(item: Candidate) -> float:
    freshness = max(0.0, 24.0 - item.freshness_hours) / 24.0
    engagement = item.likes / max(item.views, 1)
    follow_bonus = 0.25 if item.followed_creator else 0.0
    return freshness * 0.5 + min(engagement, 1.0) * 0.25 + follow_bonus


def rank(items: list[Candidate]) -> list[Candidate]:
    return sorted(items, key=score, reverse=True)
