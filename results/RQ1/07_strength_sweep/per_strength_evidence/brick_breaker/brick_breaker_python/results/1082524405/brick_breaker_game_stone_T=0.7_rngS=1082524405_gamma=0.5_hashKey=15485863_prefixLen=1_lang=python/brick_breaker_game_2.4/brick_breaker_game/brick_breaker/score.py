"""
Score management implementation for the brick breaker game.

This module defines the Score class which handles the scoring system,
including updating points and determining win/loss conditions.
"""

from typing import Optional


class Score:
    """Represents the score in the brick breaker game."""

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize the score with an optional starting value.

        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score

    @property
    def value(self) -> int:
        """
        Get the current score value.

        Returns:
            Current score value
        """
        return self._score

    def update(self, points: int) -> None:
        """
        Update the score by adding points.

        Args:
            points: Points to add to the current score
        """
        self._score += points

    def reset(self) -> None:
        """
        Reset the score to zero.
        """
        self._score = 0

    def is_winner(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """
        Check if the player has won the game.

        Args:
            bricks_destroyed: Number of bricks destroyed
            total_bricks: Total number of bricks in the game

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return bricks_destroyed >= total_bricks

    def is_game_over(self, lives: int) -> bool:
        """
        Check if the game is over due to lack of lives.

        Args:
            lives: Current number of lives remaining

        Returns:
            True if no lives remain, False otherwise
        """
        return lives <= 0