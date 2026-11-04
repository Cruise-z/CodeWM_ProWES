"""
Score tracking and game outcome rules for the brick breaker game.

This module implements the Score class which manages the player's score
and determines game win/loss conditions.
"""

from typing import Optional


class Score:
    """Tracks the player's score and game outcome conditions."""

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

    def is_game_won(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """
        Check if the game has been won.

        Args:
            bricks_destroyed: Number of bricks that have been destroyed
            total_bricks: Total number of bricks in the game

        Returns:
            True if all bricks have been destroyed, False otherwise
        """
        return bricks_destroyed >= total_bricks

    def is_game_over(self, balls_left: int) -> bool:
        """
        Check if the game is over due to lack of balls.

        Args:
            balls_left: Number of balls remaining

        Returns:
            True if no balls remain, False otherwise
        """
        return balls_left <= 0