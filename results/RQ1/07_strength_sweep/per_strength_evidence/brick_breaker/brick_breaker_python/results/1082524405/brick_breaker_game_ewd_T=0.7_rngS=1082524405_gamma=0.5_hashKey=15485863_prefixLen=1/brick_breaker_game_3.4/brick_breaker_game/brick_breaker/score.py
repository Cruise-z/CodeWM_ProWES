"""
Score tracking and win/loss conditions for the brick breaker game.

This module provides the Score class to manage game scoring,
determine win/loss conditions, and track game progress.
"""

from typing import List


class Score:
    """Manages the score and game state for the brick breaker game."""

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize the score manager.

        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0

    def update(self, points: int) -> None:
        """
        Update the score by adding points.

        Args:
            points: Number of points to add to the score
        """
        self._score += points
        self._bricks_destroyed += 1

    def get_score(self) -> int:
        """
        Get the current score.

        Returns:
            Current score value
        """
        return self._score

    def get_bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.

        Returns:
            Number of bricks destroyed
        """
        return self._bricks_destroyed

    def is_win(self, total_bricks: int) -> bool:
        """
        Check if the player has won the game.

        Args:
            total_bricks: Total number of bricks in the level

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= total_bricks

    def is_loss(self, ball_y: float, screen_height: int) -> bool:
        """
        Check if the player has lost the game.

        Args:
            ball_y: Current y-coordinate of the ball
            screen_height: Height of the game screen

        Returns:
            True if ball has gone below the screen, False otherwise
        """
        return ball_y >= screen_height