"""
Score tracking and win/loss conditions for the brick breaker game.

This module defines the Score class which handles the game's scoring system
and determines win/loss conditions based on brick destruction.
"""

from typing import Optional


class Score:
    """Handles score tracking and win/loss conditions in the brick breaker game."""

    def __init__(self, initial_points: int = 0):
        """
        Initialize the score tracker.

        Args:
            initial_points: Starting points for the game
        """
        self._points = initial_points
        self._max_points: Optional[int] = None

    @property
    def points(self) -> int:
        """
        Get the current score.

        Returns:
            Current score value
        """
        return self._points

    @points.setter
    def points(self, value: int) -> None:
        """
        Set the score to a specific value.

        Args:
            value: New score value
        """
        self._points = value

    def update(self, points: int) -> None:
        """
        Update the score by adding points.

        Args:
            points: Points to add to the current score
        """
        self._points += points

    def set_max_points(self, max_points: int) -> None:
        """
        Set the maximum possible points in the game.

        Args:
            max_points: Maximum points achievable in the game
        """
        self._max_points = max_points

    def is_win(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """
        Determine if the player has won the game.

        Args:
            bricks_destroyed: Number of bricks that have been destroyed
            total_bricks: Total number of bricks in the game

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return bricks_destroyed >= total_bricks

    def is_loss(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """
        Determine if the player has lost the game.

        Args:
            bricks_destroyed: Number of bricks that have been destroyed
            total_bricks: Total number of bricks in the game

        Returns:
            False for this implementation as loss condition is handled elsewhere
        """
        # In this basic implementation, loss is determined by other game mechanics
        # such as ball falling off the screen
        return False