"""
Score management for the brick breaker game.

This module implements the Score class which handles the game's scoring system,
including updating the score and determining win/loss conditions.
"""

from typing import Optional


class Score:
    """Manages the score and game state in the brick breaker game."""

    def __init__(self, initial_value: int = 0) -> None:
        """
        Initialize the score manager.

        Args:
            initial_value: Starting score value (default: 0)
        """
        self._value = initial_value

    @property
    def value(self) -> int:
        """
        Get the current score value.

        Returns:
            int: Current score
        """
        return self._value

    def update(self, points: int) -> None:
        """
        Update the score by adding points.

        Args:
            points: Points to add to the current score
        """
        self._value += points

    def is_win(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """
        Check if the player has won the game.

        Args:
            bricks_destroyed: Number of bricks destroyed so far
            total_bricks: Total number of bricks in the game

        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return bricks_destroyed >= total_bricks

    def is_loss(self, ball_y: float, screen_height: int) -> bool:
        """
        Check if the player has lost the game.

        Args:
            ball_y: Current y-coordinate of the ball
            screen_height: Height of the game screen

        Returns:
            bool: True if ball has fallen below the screen, False otherwise
        """
        return ball_y > screen_height