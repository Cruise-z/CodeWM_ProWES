"""
Score tracking for the Brick Breaker game.

This module defines the Score class which handles the game's scoring system
including updating the score and determining win/loss conditions.
"""

from typing import Optional


class Score:
    """Represents the score in the Brick Breaker game."""

    def __init__(self, initial_value: int = 0) -> None:
        """
        Initialize a new Score instance.

        Args:
            initial_value: Initial score value (default: 0)
        """
        self._value: int = initial_value

    @property
    def value(self) -> int:
        """
        Get the current score value.

        Returns:
            The current score
        """
        return self._value

    def update(self, points: int) -> None:
        """
        Update the score by adding points.

        Args:
            points: Points to add to the current score
        """
        self._value += points

    def reset(self) -> None:
        """
        Reset the score to zero.
        """
        self._value = 0

    def is_win(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """
        Check if the player has won the game.

        Args:
            bricks_destroyed: Number of bricks destroyed so far
            total_bricks: Total number of bricks in the game

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return bricks_destroyed >= total_bricks

    def is_loss(self, bricks_remaining: int) -> bool:
        """
        Check if the player has lost the game.

        Args:
            bricks_remaining: Number of bricks remaining

        Returns:
            True if no bricks remain, False otherwise
        """
        return bricks_remaining <= 0