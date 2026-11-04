"""
Score tracking and win/loss conditions for the brick breaker game.

This module implements the Score class which handles the game's scoring system
and determines win/loss conditions based on the number of bricks destroyed.
"""

from typing import Optional


class Score:
    """Tracks the player's score and game state in the brick breaker game."""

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

    def is_win(self, total_bricks: int, destroyed_bricks: int) -> bool:
        """
        Check if the player has won the game.

        A player wins when all bricks have been destroyed.

        Args:
            total_bricks: Total number of bricks in the game
            destroyed_bricks: Number of bricks that have been destroyed

        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return destroyed_bricks >= total_bricks

    def is_loss(self, ball_y_position: float, screen_height: float) -> bool:
        """
        Check if the player has lost the game.

        A player loses when the ball falls below the screen.

        Args:
            ball_y_position: Current y-coordinate of the ball
            screen_height: Height of the game screen

        Returns:
            bool: True if the ball has fallen below the screen, False otherwise
        """
        return ball_y_position > screen_height