"""
Score tracking and game end conditions for the Brick Breaker game.

This module defines the Score class which handles scoring logic,
win/loss conditions, and game state management based on score.
"""

from typing import Optional


class Score:
    """Tracks the player's score and determines game end conditions."""

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize the score tracker.

        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._max_score = 0

    @property
    def value(self) -> int:
        """
        Get the current score.

        Returns:
            Current score value
        """
        return self._score

    @property
    def max_score(self) -> int:
        """
        Get the maximum score achieved.

        Returns:
            Maximum score value
        """
        return self._max_score

    def update(self, points: int) -> None:
        """
        Update the score by adding points.

        Args:
            points: Number of points to add to the score
        """
        self._score += points
        if self._score > self._max_score:
            self._max_score = self._score

    def reset(self) -> None:
        """Reset the current score to zero."""
        self._score = 0

    def is_win(self, total_bricks: int) -> bool:
        """
        Check if the player has won the game.

        A win occurs when all bricks have been destroyed.

        Args:
            total_bricks: Total number of bricks in the game

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return self._score >= total_bricks * 10  # Assume 10 points per brick

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.

        A loss occurs when the ball falls below the paddle.

        Returns:
            True if the game is lost, False otherwise
        """
        # In a real implementation, this would check if the ball is below the paddle
        # For now, we assume no loss condition is met
        return False

    def get_game_status(self, total_bricks: int) -> str:
        """
        Get the current game status message.

        Args:
            total_bricks: Total number of bricks in the game

        Returns:
            Status message indicating win, loss, or ongoing game
        """
        if self.is_win(total_bricks):
            return "Win"
        elif self.is_loss():
            return "Loss"
        else:
            return "Ongoing"