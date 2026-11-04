"""
Score and win/loss rules for the Brick Breaker game.

This module defines the Score class which handles the scoring system
and determines win/loss conditions based on brick destruction.
"""

from typing import List
from .brick import Brick


class Score:
    """Represents the scoring system in the Brick Breaker game."""

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize the score with an optional starting value.

        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score

    @property
    def value(self) -> int:
        """
        Get the current score value.

        Returns:
            Current score as an integer
        """
        return self._score

    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks.

        Args:
            bricks: List of brick objects to check for destruction
        """
        # Count destroyed bricks and update score
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        self._score = destroyed_count * 10  # 10 points per brick

    def is_win(self, bricks: List[Brick]) -> bool:
        """
        Check if the player has won the game.

        Args:
            bricks: List of brick objects to check

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return all(brick.destroyed for brick in bricks)

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.
        
        Note: This implementation assumes loss condition is handled elsewhere
        (e.g., when ball goes below paddle).
        
        Returns:
            False by default as loss condition is not defined in this module
        """
        # Loss condition would typically be checked elsewhere in the game loop
        # This module only handles scoring and win conditions
        return False