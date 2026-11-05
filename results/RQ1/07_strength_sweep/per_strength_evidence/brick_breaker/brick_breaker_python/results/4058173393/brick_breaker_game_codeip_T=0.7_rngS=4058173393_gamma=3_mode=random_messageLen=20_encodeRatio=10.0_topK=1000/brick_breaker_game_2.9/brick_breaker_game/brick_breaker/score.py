"""Score tracking and win/loss condition module for the Brick Breaker game."""

from typing import List
from .brick import Brick


class Score:
    """Tracks the player's score and determines game win/loss conditions."""

    def __init__(self, initial_score: int = 0):
        """Initialize the score tracker.

        Args:
            initial_score: Starting score value (default: 0).
        """
        self._score = initial_score

    @property
    def value(self) -> int:
        """Get the current score.

        Returns:
            int: The current score.
        """
        return self._score

    def update(self, bricks: List[Brick]) -> None:
        """Update the score based on destroyed bricks.

        Args:
            bricks: List of all bricks in the game.
        """
        # Count destroyed bricks and update score
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        self._score = destroyed_count * 10  # 10 points per brick

    def check_win(self, bricks: List[Brick]) -> bool:
        """Check if all bricks have been destroyed.

        Args:
            bricks: List of all bricks in the game.

        Returns:
            bool: True if all bricks are destroyed, False otherwise.
        """
        return all(brick.destroyed for brick in bricks)

    def check_loss(self, bricks: List[Brick]) -> bool:
        """Check if the game is lost (no bricks remaining).

        Args:
            bricks: List of all bricks in the game.

        Returns:
            bool: True if no bricks remain, False otherwise.
        """
        return len(bricks) == 0