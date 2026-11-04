"""
Score tracking and game end conditions for the brick breaker game.

This module implements the Score class which manages the player's score
and determines win/loss conditions based on brick destruction.
"""

from typing import Optional


class Score:
    """Manages the player's score and game end conditions."""

    def __init__(self, initial_value: int = 0) -> None:
        """
        Initialize the score tracker.

        Args:
            initial_value: Starting score value (default: 0)
        """
        self._value = initial_value

    @property
    def value(self) -> int:
        """
        Get the current score.

        Returns:
            Current score value
        """
        return self._value

    def update(self, points: int) -> None:
        """
        Update the score by adding points.

        Args:
            points: Points to add to the current score
        """
        self._value += points

    def is_win(self, total_bricks: int, destroyed_bricks: int) -> bool:
        """
        Check if the player has won the game.

        Args:
            total_bricks: Total number of bricks in the game
            destroyed_bricks: Number of bricks already destroyed

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return destroyed_bricks >= total_bricks

    def is_loss(self, lives: int) -> bool:
        """
        Check if the player has lost the game.

        Args:
            lives: Number of remaining lives

        Returns:
            True if no lives remain, False otherwise
        """
        return lives <= 0