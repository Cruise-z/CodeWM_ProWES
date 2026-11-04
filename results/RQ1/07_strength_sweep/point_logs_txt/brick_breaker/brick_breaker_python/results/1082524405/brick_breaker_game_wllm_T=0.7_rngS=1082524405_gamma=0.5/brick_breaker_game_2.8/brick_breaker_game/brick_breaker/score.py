"""
Score tracking and game end conditions for the Brick Breaker game.

This module defines the Score class which handles the scoring system
and determines when the player wins or loses the game.
"""

from typing import Optional


class Score:
    """Tracks the player's score and game state in the Brick Breaker game."""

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
            The current score
        """
        return self._value

    def update(self, points: int) -> None:
        """
        Update the score by adding points.

        Args:
            points: Number of points to add to the score
        """
        self._value += points

    def reset(self) -> None:
        """Reset the score to zero."""
        self._value = 0

    def is_win(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """
        Check if the player has won the game.

        Args:
            bricks_destroyed: Number of bricks destroyed so far
            total_bricks: Total number of bricks in the level

        Returns:
            True if all bricks have been destroyed, False otherwise
        """
        return bricks_destroyed >= total_bricks

    def is_loss(self, balls_lost: int, max_balls: int) -> bool:
        """
        Check if the player has lost the game.

        Args:
            balls_lost: Number of balls that have been lost
            max_balls: Maximum allowed balls before game over

        Returns:
            True if maximum balls have been lost, False otherwise
        """
        return balls_lost >= max_balls