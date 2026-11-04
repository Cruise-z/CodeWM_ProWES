"""
Score tracking and win/loss conditions for the brick breaker game.

This module defines the Score class which handles the scoring system
and determines game over conditions.
"""

from typing import Optional


class Score:
    """Represents the score tracking system for the brick breaker game."""

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize the score tracker.

        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._lives = 3
        self._level = 1

    @property
    def value(self) -> int:
        """
        Get the current score value.

        Returns:
            Current score
        """
        return self._score

    @property
    def lives(self) -> int:
        """
        Get the remaining lives.

        Returns:
            Remaining lives
        """
        return self._lives

    @property
    def level(self) -> int:
        """
        Get the current level.

        Returns:
            Current level
        """
        return self._level

    def update(self, points: int = 10) -> None:
        """
        Update the score by adding points.

        Args:
            points: Points to add to the score (default: 10)
        """
        self._score += points

    def lose_life(self) -> None:
        """
        Decrease the number of lives by one.
        """
        self._lives -= 1

    def next_level(self) -> None:
        """
        Advance to the next level.
        """
        self._level += 1

    def is_game_over(self) -> bool:
        """
        Check if the game is over (no lives remaining).

        Returns:
            True if game is over, False otherwise
        """
        return self._lives <= 0

    def is_level_complete(self, destroyed_bricks: int, total_bricks: int) -> bool:
        """
        Check if the current level is complete.

        Args:
            destroyed_bricks: Number of bricks destroyed
            total_bricks: Total number of bricks in the level

        Returns:
            True if level is complete, False otherwise
        """
        return destroyed_bricks >= total_bricks

    def reset(self) -> None:
        """
        Reset the score, lives, and level to initial values.
        """
        self._score = 0
        self._lives = 3
        self._level = 1