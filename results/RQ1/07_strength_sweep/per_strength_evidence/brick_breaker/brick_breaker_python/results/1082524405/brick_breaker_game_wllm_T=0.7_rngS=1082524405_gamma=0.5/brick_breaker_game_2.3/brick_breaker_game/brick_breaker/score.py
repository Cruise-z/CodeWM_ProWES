"""
Score and win/loss rules for the Brick Breaker game.

This module defines the Score class which handles the scoring system
and determines win/loss conditions based on the game progress.
"""

from typing import Optional


class Score:
    """Represents the scoring system in the Brick Breaker game."""

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize the score with an optional starting value.

        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._max_score = 0

    def update(self, points: int) -> None:
        """
        Update the score by adding points.

        Args:
            points: Number of points to add to the score
        """
        self._score += points
        if self._score > self._max_score:
            self._max_score = self._score

    def get_score(self) -> int:
        """
        Get the current score.

        Returns:
            Current score value
        """
        return self._score

    def get_max_score(self) -> int:
        """
        Get the maximum score achieved so far.

        Returns:
            Maximum score value
        """
        return self._max_score

    def reset(self) -> None:
        """
        Reset the score to zero.
        """
        self._score = 0
        self._max_score = 0

    def is_win(self, total_bricks: int, destroyed_bricks: int) -> bool:
        """
        Check if the player has won the game.

        Args:
            total_bricks: Total number of bricks in the game
            destroyed_bricks: Number of bricks that have been destroyed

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