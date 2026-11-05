"""
Score tracking and game end conditions for the Brick Breaker game.

This module defines the Score class which handles the scoring system
and determines win/lose conditions based on brick destruction.
"""

from typing import List
from .brick import Brick


class Score:
    """Tracks the player's score and game state in the Brick Breaker game."""

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize the score tracker.

        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0

    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks.

        Args:
            bricks: List of all bricks in the game
        """
        # Count destroyed bricks and update score
        destroyed_count = sum(1 for brick in bricks if brick.is_destroyed())
        self._bricks_destroyed = destroyed_count
        # Simple scoring: 10 points per brick destroyed
        self._score = self._bricks_destroyed * 10

    def get_score(self) -> int:
        """
        Get the current score.

        Returns:
            The current score value
        """
        return self._score

    def get_bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.

        Returns:
            Number of destroyed bricks
        """
        return self._bricks_destroyed

    def is_win(self, total_bricks: int) -> bool:
        """
        Check if the player has won the game.

        Args:
            total_bricks: Total number of bricks in the game

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= total_bricks

    def is_lose(self) -> bool:
        """
        Check if the player has lost the game.
        Note: This implementation assumes loss condition is handled elsewhere,
        such as when ball falls below paddle.

        Returns:
            Always returns False in this basic implementation
        """
        # Basic implementation - could be extended to check if ball is out of play
        return False