"""
Score tracking and game end conditions for the Brick Breaker game.

This module defines the Score class which handles updating the player's score
and determining win/lose conditions based on the game state.
"""

from typing import Optional


class Score:
    """Tracks the player's score and game end conditions."""

    def __init__(self) -> None:
        """Initialize the score tracker with a starting value of 0."""
        self._value = 0

    @property
    def value(self) -> int:
        """
        Get the current score value.

        Returns:
            The current score as an integer
        """
        return self._value

    def update(self, points: int) -> None:
        """
        Update the score by adding points.

        Args:
            points: Number of points to add to the current score
        """
        self._value += points

    def is_win(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """
        Check if the player has won the game.

        A player wins when all bricks have been destroyed.

        Args:
            bricks_destroyed: Number of bricks that have been destroyed
            total_bricks: Total number of bricks in the game

        Returns:
            True if all bricks have been destroyed, False otherwise
        """
        return bricks_destroyed >= total_bricks

    def is_loss(self, lives: int) -> bool:
        """
        Check if the player has lost the game.

        A player loses when they run out of lives.

        Args:
            lives: Current number of lives remaining

        Returns:
            True if no lives remain, False otherwise
        """
        return lives <= 0