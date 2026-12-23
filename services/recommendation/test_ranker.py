import unittest
from ranker import Candidate, rank


class RankerTests(unittest.TestCase):
    def test_followed_creator_gets_small_boost(self):
        followed = Candidate("a", 3, 10, 100, True)
        other = Candidate("b", 3, 10, 100, False)
        self.assertEqual(rank([other, followed])[0].video_id, "a")

    def test_rank_is_deterministic(self):
        items = [Candidate("old", 48, 1, 100), Candidate("new", 1, 2, 10)]
        self.assertEqual(rank(items), rank(items))


if __name__ == "__main__":
    unittest.main()
