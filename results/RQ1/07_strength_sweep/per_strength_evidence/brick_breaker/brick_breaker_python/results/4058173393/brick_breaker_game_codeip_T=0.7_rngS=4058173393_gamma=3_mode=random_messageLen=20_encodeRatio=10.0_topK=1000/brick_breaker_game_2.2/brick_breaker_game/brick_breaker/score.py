"""Score tracking and win/loss conditions for the Brick Breaker game."""

from typing import List
from .brick import Brick


class Score:
    """Tracks the player's score and determines game win/loss conditions."""

    def __init__(self, initial_score: int = 0) -> None:
        """Initialize the score tracker.

        Args:
            initial_score: The starting score value.
        """
        self._score = initial_score

    def update(self, bricks: List[Brick]) -> None:
        """Update the score based on destroyed bricks.

        Args:
            bricks: List of all bricks in the game.
        """
        # Count destroyed bricks and update score
        destroyed_count = sum(1 for brick in bricks if brick.is_destroyed())
        self._score = destroyed_count * 10  # 10 points per brick

    def get_score(self) -> int:
        """Get the current score.

        Returns:
            The current score value.
        """
        return self._score

    def is_win(self, bricks: List[Brick]) -> bool:
        """Check if the player has won the game.

        Args:
            bricks: List of all bricks in the game.

        Returns:
            True if all bricks are destroyed, False otherwise.
        """
        return all(brick.is_destroyed() for brick in bricks)

    def is_loss(self) -> bool:
        """Check if the player has lost the game.

        Returns:
            Always returns False for this implementation as loss condition
            is determined by other factors (e.g., ball falling below paddle).
        """
        # In a more complex implementation, this might check if ball is lost
        # For now, we assume the game continues until all bricks are destroyed
        return False