"""
Score tracking and win/loss conditions for the Brick Breaker game.

This module manages the player's score and determines game end conditions
based on brick destruction and ball loss.
"""

from typing import List
from .brick import Brick


class Score:
    """Manages the game score and win/loss conditions."""

    def __init__(self, initial_score: int = 0):
        """
        Initialize the score manager.

        Args:
            initial_score (int): The starting score for the game.
        """
        self._score = initial_score
        self._bricks_destroyed = 0

    @property
    def points(self) -> int:
        """
        Get the current score.

        Returns:
            int: The current score.
        """
        return self._score

    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.

        Returns:
            int: The number of bricks destroyed.
        """
        return self._bricks_destroyed

    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks.

        Args:
            bricks (List[Brick]): List of all bricks in the game.
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        
        # Update score if new bricks were destroyed
        if destroyed_count > self._bricks_destroyed:
            # Award points for each destroyed brick
            self._score += (destroyed_count - self._bricks_destroyed) * 10
            self._bricks_destroyed = destroyed_count

    def is_win(self, total_bricks: int) -> bool:
        """
        Check if the player has won the game.

        A win occurs when all bricks have been destroyed.

        Args:
            total_bricks (int): Total number of bricks in the game.

        Returns:
            bool: True if all bricks are destroyed, False otherwise.
        """
        return self._bricks_destroyed >= total_bricks

    def reset(self) -> None:
        """
        Reset the score and brick destruction count.
        """
        self._score = 0
        self._bricks_destroyed = 0