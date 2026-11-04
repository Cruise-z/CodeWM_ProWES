"""
Score tracking and game end conditions for the Brick Breaker game.

This module handles score calculation, win/loss conditions,
and game state management based on scoring.
"""

from typing import List
from .brick import Brick


class Score:
    """Manages the score and game end conditions for the Brick Breaker game."""

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize the score tracker.

        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0

    @property
    def value(self) -> int:
        """
        Get the current score.

        Returns:
            Current score value
        """
        return self._score

    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.

        Returns:
            Number of destroyed bricks
        """
        return self._bricks_destroyed

    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks.

        Args:
            bricks: List of all bricks in the game
        """
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        if destroyed_count > self._bricks_destroyed:
            # Award points for newly destroyed bricks
            new_destroyed = destroyed_count - self._bricks_destroyed
            self._score += new_destroyed * 10
            self._bricks_destroyed = destroyed_count

    def is_win(self, total_bricks: int) -> bool:
        """
        Check if the player has won the game.

        Args:
            total_bricks: Total number of bricks in the game

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= total_bricks

    def reset(self) -> None:
        """
        Reset the score to initial values.
        """
        self._score = 0
        self._bricks_destroyed = 0