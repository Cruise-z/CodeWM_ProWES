"""Score tracking and win/loss conditions for the Brick Breaker game."""

from typing import List
from .brick import Brick


class Score:
    """Tracks the player's score and determines game end conditions."""

    def __init__(self, initial_score: int = 0):
        """Initialize the score tracker.

        Args:
            initial_score: The starting score value.
        """
        self._score = initial_score
        self._bricks_destroyed = 0

    def update(self, bricks: List[Brick]) -> None:
        """Update the score based on destroyed bricks.

        Args:
            bricks: List of all bricks in the game.
        """
        destroyed_count = sum(1 for brick in bricks if brick.is_destroyed())
        if destroyed_count > self._bricks_destroyed:
            self._score += (destroyed_count - self._bricks_destroyed) * 10
            self._bricks_destroyed = destroyed_count

    def get_score(self) -> int:
        """Get the current score.

        Returns:
            int: The current score.
        """
        return self._score

    def is_win(self, bricks: List[Brick]) -> bool:
        """Check if all bricks have been destroyed.

        Args:
            bricks: List of all bricks in the game.

        Returns:
            bool: True if all bricks are destroyed, False otherwise.
        """
        return all(brick.is_destroyed() for brick in bricks)

    def is_loss(self, bricks: List[Brick]) -> bool:
        """Check if the game is lost (no bricks left).

        Args:
            bricks: List of all bricks in the game.

        Returns:
            bool: True if no bricks remain, False otherwise.
        """
        return len(bricks) == 0