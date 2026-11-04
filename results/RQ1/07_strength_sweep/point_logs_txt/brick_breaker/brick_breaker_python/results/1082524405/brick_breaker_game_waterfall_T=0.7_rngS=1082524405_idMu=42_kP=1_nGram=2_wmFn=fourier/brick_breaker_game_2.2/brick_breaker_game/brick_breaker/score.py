"""
Score tracking and win/loss conditions for the brick breaker game.

This module provides the Score class which manages the player's score
and determines game win/loss states based on brick destruction.
"""

from typing import Optional


class Score:
    """Manages the score and win/loss conditions in the brick breaker game."""

    def __init__(self, initial_points: int = 0):
        """
        Initialize the score tracker.

        Args:
            initial_points: Starting points for the score
        """
        self.points = initial_points
        self._max_points: Optional[int] = None

    def update(self, points: int) -> None:
        """
        Update the score by adding points.

        Args:
            points: Points to add to the current score
        """
        self.points += points

    def set_max_points(self, max_points: int) -> None:
        """
        Set the maximum points needed to win the game.

        Args:
            max_points: Total points required to win
        """
        self._max_points = max_points

    def is_win(self) -> bool:
        """
        Check if the player has won the game.

        Returns:
            True if all bricks have been destroyed and max points reached, False otherwise
        """
        return self._max_points is not None and self.points >= self._max_points

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.

        Returns:
            Currently always returns False as loss condition is not defined in the design
        """
        # Loss condition could be added later (e.g., ball falling off screen)
        return False