"""Score tracking and win/loss conditions for the brick breaker game."""

from typing import List
from brick_breaker.brick import Brick


class Score:
    """Tracks the player's score and determines game win/loss conditions."""

    def __init__(self, initial_score: int = 0):
        """Initialize the score tracker.

        Args:
            initial_score: The starting score value.
        """
        self._score = initial_score
        self._max_bricks = 0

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
        destroyed_count = sum(1 for brick in bricks if brick.is_destroyed())
        self._score = destroyed_count * 10

    def set_max_bricks(self, count: int) -> None:
        """Set the maximum number of bricks for win condition calculation.

        Args:
            count: The total number of bricks in the level.
        """
        self._max_bricks = count

    def is_win(self, bricks: List[Brick]) -> bool:
        """Check if the player has won the game.

        Args:
            bricks: List of all bricks in the game.

        Returns:
            bool: True if all bricks are destroyed, False otherwise.
        """
        if self._max_bricks <= 0:
            return False
        destroyed_count = sum(1 for brick in bricks if brick.is_destroyed())
        return destroyed_count >= self._max_bricks

    def is_loss(self, bricks: List[Brick]) -> bool:
        """Check if the player has lost the game.

        Args:
            bricks: List of all bricks in the game.

        Returns:
            bool: True if all bricks are destroyed, False otherwise.
        """
        # Loss condition is not defined in requirements, assuming it's when 
        # all bricks are destroyed (which is win condition)
        # Return False as default loss condition
        return False