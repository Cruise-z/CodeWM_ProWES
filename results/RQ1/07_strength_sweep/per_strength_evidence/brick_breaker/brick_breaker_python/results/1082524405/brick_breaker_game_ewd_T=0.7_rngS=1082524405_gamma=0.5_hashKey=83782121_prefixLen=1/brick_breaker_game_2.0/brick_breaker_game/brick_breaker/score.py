"""
Score tracking and game end conditions for the Brick Breaker game.

This module handles the scoring system and determines when the game is won or lost.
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
        self._bricks_destroyed = 0

    @property
    def value(self) -> int:
        """
        Get the current score.

        Returns:
            Current score value
        """
        return self._score

    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.

        Returns:
            Number of bricks destroyed
        """
        return self._bricks_destroyed

    def update(self, points: int = 10) -> None:
        """
        Update the score by adding points.

        Args:
            points: Points to add to the score (default: 10)
        """
        self._score += points
        self._bricks_destroyed += 1

    def is_game_won(self, total_bricks: int) -> bool:
        """
        Check if the game is won.

        Args:
            total_bricks: Total number of bricks in the level

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= total_bricks

    def is_game_lost(self, lives: int) -> bool:
        """
        Check if the game is lost.

        Args:
            lives: Remaining lives of the player

        Returns:
            True if no lives remain, False otherwise
        """
        return lives <= 0

    def reset(self) -> None:
        """
        Reset the score and bricks destroyed count.
        """
        self._score = 0
        self._bricks_destroyed = 0