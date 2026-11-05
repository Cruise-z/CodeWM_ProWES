"""
Score management for the Brick Breaker game.

This module defines the Score class responsible for tracking and updating
the player's score throughout the game.
"""

from typing import Union


class Score:
    """Manages the score for the Brick Breaker game."""

    def __init__(self, initial_value: int = 0) -> None:
        """
        Initialize the score with an optional initial value.

        Args:
            initial_value: Starting score value (default: 0)
        """
        self._value = initial_value

    @property
    def value(self) -> int:
        """
        Get the current score value.

        Returns:
            Current score value
        """
        return self._value

    def update(self, points: Union[int, float]) -> None:
        """
        Update the score by adding points.

        Args:
            points: Points to add to the score
        """
        if isinstance(points, float):
            points = int(points)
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
            bricks_destroyed: Number of bricks destroyed
            total_bricks: Total number of bricks in the level

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return bricks_destroyed >= total_bricks

    def is_loss(self, lives: int) -> bool:
        """
        Check if the player has lost the game.

        Args:
            lives: Number of remaining lives

        Returns:
            True if no lives remain, False otherwise
        """
        return lives <= 0