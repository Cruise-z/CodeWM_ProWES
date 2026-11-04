"""
Score tracking and game end conditions for the Brick Breaker game.

This module handles the scoring system and determines when the game is won or lost.
"""

from typing import Optional


class Score:
    """Manages the score and game end conditions for the Brick Breaker game."""

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize a new Score instance.

        Args:
            initial_score: The starting score for the game (default is 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0

    @property
    def value(self) -> int:
        """
        Get the current score.

        Returns:
            The current score value
        """
        return self._score

    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.

        Returns:
            The number of bricks that have been destroyed
        """
        return self._bricks_destroyed

    def update(self, points: int = 10) -> None:
        """
        Update the score by adding points.

        Args:
            points: Points to add to the score (default is 10)
        """
        self._score += points

    def increment_bricks_destroyed(self) -> None:
        """
        Increment the count of destroyed bricks.
        """
        self._bricks_destroyed += 1

    def is_game_won(self, total_bricks: int) -> bool:
        """
        Check if the game has been won.

        Args:
            total_bricks: The total number of bricks in the game

        Returns:
            True if all bricks have been destroyed, False otherwise
        """
        return self._bricks_destroyed >= total_bricks

    def is_game_lost(self, lives: int) -> bool:
        """
        Check if the game has been lost due to running out of lives.

        Args:
            lives: The number of remaining lives

        Returns:
            True if no lives remain, False otherwise
        """
        return lives <= 0