"""
Score tracking and win/loss conditions for the brick breaker game.

This module defines the Score class which handles the game's scoring system
and determines when the player wins or loses.
"""

from typing import Optional


class Score:
    """Handles score tracking and win/loss conditions for the game."""

    def __init__(self, initial_points: int = 0):
        """
        Initialize the score tracker.

        Args:
            initial_points: Starting points for the game
        """
        self.points = initial_points
        self.max_points: Optional[int] = None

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
            max_points: Maximum points required for victory
        """
        self.max_points = max_points

    def is_winner(self) -> bool:
        """
        Check if the player has won the game.

        Returns:
            True if the player has reached the maximum points, False otherwise
        """
        if self.max_points is None:
            return False
        return self.points >= self.max_points

    def is_loser(self) -> bool:
        """
        Check if the player has lost the game.

        Note: This implementation assumes the game ends when the ball
        goes below the paddle. This method should be extended based on
        specific game rules.

        Returns:
            Always returns False in this basic implementation
        """
        # Basic implementation - could be extended to check lives or other conditions
        return False