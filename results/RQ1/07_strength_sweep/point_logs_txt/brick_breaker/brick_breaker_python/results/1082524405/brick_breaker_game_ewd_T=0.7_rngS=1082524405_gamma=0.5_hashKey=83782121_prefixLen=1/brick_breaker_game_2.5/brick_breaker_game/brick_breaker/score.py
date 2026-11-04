"""
Score tracking and game end conditions for the Brick Breaker game.

This module provides the Score class which manages the player's score
and determines win/loss conditions based on game progress.
"""

from typing import Optional


class Score:
    """Manages the score and game end conditions for the Brick Breaker game."""

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize the score tracker.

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
        Get the highest score achieved so far.

        Returns:
            Maximum score achieved
        """
        return self._max_score

    def is_game_won(self, total_bricks: int, destroyed_bricks: int) -> bool:
        """
        Check if the game has been won.

        Args:
            total_bricks: Total number of bricks in the game
            destroyed_bricks: Number of bricks that have been destroyed

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return destroyed_bricks >= total_bricks

    def is_game_lost(self, lives: int) -> bool:
        """
        Check if the game has been lost.

        Args:
            lives: Number of remaining lives

        Returns:
            True if no lives remain, False otherwise
        """
        return lives <= 0

    def reset(self) -> None:
        """
        Reset the score to zero.
        """
        self._score = 0
        self._max_score = 0