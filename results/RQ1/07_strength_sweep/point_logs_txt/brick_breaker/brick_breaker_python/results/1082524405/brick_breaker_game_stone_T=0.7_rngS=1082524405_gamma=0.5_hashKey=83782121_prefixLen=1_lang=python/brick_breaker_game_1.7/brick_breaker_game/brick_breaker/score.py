"""
Score tracking and win/loss conditions for the Brick Breaker game.

This module manages the game score and determines win/loss conditions
based on the number of destroyed bricks.
"""

from typing import List
from .brick import Brick


class Score:
    """Manages the score and game state in the Brick Breaker game."""

    def __init__(self, initial_score: int = 0):
        """
        Initialize the score manager.

        Args:
            initial_score (int): The starting score for the game.
        """
        self._score = initial_score
        self._bricks_destroyed = 0

    @property
    def value(self) -> int:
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
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        if destroyed_count > self._bricks_destroyed:
            # Award points for each new destroyed brick
            self._score += (destroyed_count - self._bricks_destroyed) * 10
            self._bricks_destroyed = destroyed_count

    def check_win_condition(self, total_bricks: int) -> bool:
        """
        Check if the player has won the game.

        Args:
            total_bricks (int): Total number of bricks in the game.

        Returns:
            bool: True if all bricks are destroyed, False otherwise.
        """
        return self._bricks_destroyed >= total_bricks

    def check_loss_condition(self, bricks: List[Brick]) -> bool:
        """
        Check if the player has lost the game (no bricks left).

        Args:
            bricks (List[Brick]): List of all bricks in the game.

        Returns:
            bool: True if no bricks are left, False otherwise.
        """
        return len(bricks) == 0