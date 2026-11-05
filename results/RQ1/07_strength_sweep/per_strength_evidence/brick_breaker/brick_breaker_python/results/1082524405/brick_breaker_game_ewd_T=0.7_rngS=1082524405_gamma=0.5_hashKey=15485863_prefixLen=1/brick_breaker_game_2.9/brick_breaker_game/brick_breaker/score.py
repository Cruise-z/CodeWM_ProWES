"""
Score tracking and win/loss conditions for the brick breaker game.

This module defines the Score class which handles scoring logic,
checking win/loss conditions, and managing the score state.
"""

from typing import List


class Score:
    """Tracks the player's score and game status in the brick breaker game."""

    def __init__(self, initial_score: int = 0):
        """
        Initialize the score tracker.

        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0

    def update(self, bricks_destroyed: int) -> None:
        """
        Update the score based on bricks destroyed.

        Args:
            bricks_destroyed: Number of bricks destroyed in the last frame
        """
        self._bricks_destroyed += bricks_destroyed
        # Each brick destroyed gives 10 points
        self._score += bricks_destroyed * 10

    def get_score(self) -> int:
        """
        Get the current score.

        Returns:
            Current score value
        """
        return self._score

    def get_bricks_destroyed(self) -> int:
        """
        Get the total number of bricks destroyed.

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

    def is_loss(self, ball_lost: bool) -> bool:
        """
        Check if the player has lost the game.

        Args:
            ball_lost: True if the ball has gone below the paddle, False otherwise

        Returns:
            True if the ball was lost, False otherwise
        """
        return ball_lost

    def reset(self) -> None:
        """Reset the score and bricks destroyed count."""
        self._score = 0
        self._bricks_destroyed = 0