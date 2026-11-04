"""
Score tracking and game end conditions for the Brick Breaker game.

This module defines the Score class which handles the scoring system
and determines win/lose conditions based on the game state.
"""

from typing import Optional


class Score:
    """Tracks the player's score and game end conditions."""

    def __init__(self, initial_value: int = 0) -> None:
        """
        Initialize the score with an optional starting value.

        Args:
            initial_value: Starting score value (default: 0)
        """
        self._value = initial_value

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
            points: Number of points to add to the score
        """
        self._value += points

    def is_win(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """
        Check if the player has won the game.

        Args:
            bricks_destroyed: Number of bricks already destroyed
            total_bricks: Total number of bricks in the level

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return bricks_destroyed >= total_bricks

    def is_loss(self, lives: int) -> bool:
        """
        Check if the player has lost the game.

        Args:
            lives: Current number of lives remaining

        Returns:
            True if no lives remain, False otherwise
        """
        return lives <= 0