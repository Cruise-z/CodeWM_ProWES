"""Score tracking and win/lose conditions for the brick breaker game."""

from typing import List
from brick_breaker.brick import Brick


class Score:
    """Tracks the player's score and determines win/lose conditions."""

    def __init__(self, initial_score: int = 0):
        """Initialize the score tracker.

        Args:
            initial_score: The starting score value.
        """
        self._score = initial_score

    @property
    def value(self) -> int:
        """Get the current score value.

        Returns:
            int: The current score.
        """
        return self._score

    def update(self, bricks: List[Brick]) -> None:
        """Update the score based on destroyed bricks.

        Args:
            bricks: List of all bricks in the game.
        """
        destroyed_bricks = [brick for brick in bricks if brick.destroyed]
        self._score += len(destroyed_bricks) * 10

    def check_win(self, bricks: List[Brick]) -> bool:
        """Check if all bricks have been destroyed.

        Args:
            bricks: List of all bricks in the game.

        Returns:
            bool: True if all bricks are destroyed, False otherwise.
        """
        return all(brick.destroyed for brick in bricks)

    def check_lose(self, bricks: List[Brick]) -> bool:
        """Check if the game is lost (no bricks left).

        Args:
            bricks: List of all bricks in the game.

        Returns:
            bool: True if no bricks remain, False otherwise.
        """
        return len(bricks) == 0