"""
Score tracking and game end conditions for the Brick Breaker game.

This module defines the Score class which handles scoring logic
and determines win/loss conditions based on game progress.
"""

import pygame
from typing import Optional


class Score:
    """Tracks the player's score and game state in the Brick Breaker game."""

    def __init__(self) -> None:
        """Initialize a new Score instance with zero score."""
        self._value = 0
        self._max_score = 0

    @property
    def value(self) -> int:
        """
        Get the current score.

        Returns:
            The current score value
        """
        return self._value

    @property
    def max_score(self) -> int:
        """
        Get the maximum possible score.

        Returns:
            The maximum score value
        """
        return self._max_score

    def update(self, points: int) -> None:
        """
        Update the score by adding points.

        Args:
            points: Number of points to add to the score
        """
        self._value += points

    def set_max_score(self, max_score: int) -> None:
        """
        Set the maximum possible score for the game.

        Args:
            max_score: Maximum score that can be achieved
        """
        self._max_score = max_score

    def is_win(self) -> bool:
        """
        Check if the player has won the game.

        Returns:
            True if the current score equals or exceeds the maximum score, False otherwise
        """
        return self._value >= self._max_score

    def is_loss(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """
        Check if the player has lost the game.

        Args:
            bricks_destroyed: Number of bricks that have been destroyed
            total_bricks: Total number of bricks in the game

        Returns:
            True if all bricks are destroyed and the player hasn't won, False otherwise
        """
        # For simplicity, we assume loss occurs when all bricks are destroyed
        # and the player hasn't won yet (though this scenario shouldn't happen in normal gameplay)
        return bricks_destroyed >= total_bricks and not self.is_win()

    def reset(self) -> None:
        """Reset the score to zero."""
        self._value = 0