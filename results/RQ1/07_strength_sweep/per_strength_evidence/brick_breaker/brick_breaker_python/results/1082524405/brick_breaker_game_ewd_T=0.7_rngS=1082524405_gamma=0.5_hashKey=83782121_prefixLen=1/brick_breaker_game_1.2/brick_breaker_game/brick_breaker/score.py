"""
Score tracking and game end conditions for the Brick Breaker game.

This module handles score calculation, win/loss conditions,
and game state management based on scoring.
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
        self._max_bricks = 0
        self._bricks_destroyed = 0

    @property
    def value(self) -> int:
        """
        Get the current score.

        Returns:
            The current score value
        """
        return self._score

    def update(self, points: int = 10) -> None:
        """
        Update the score by adding points.

        Args:
            points: Points to add to the score (default: 10)
        """
        self._score += points

    def set_max_bricks(self, count: int) -> None:
        """
        Set the maximum number of bricks in the game.

        Args:
            count: Total number of bricks in the level
        """
        self._max_bricks = count
        self._bricks_destroyed = 0

    def increment_destroyed(self) -> None:
        """
        Increment the count of destroyed bricks.
        """
        self._bricks_destroyed += 1

    def is_win(self) -> bool:
        """
        Check if the player has won the game.

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return self._max_bricks > 0 and self._bricks_destroyed >= self._max_bricks

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.

        Returns:
            True if the ball has fallen below the paddle, False otherwise
        """
        # In a real implementation, this would check if the ball is out of bounds
        # For now, we'll assume the game continues until all bricks are destroyed
        return False

    def reset(self) -> None:
        """
        Reset the score to zero and clear brick counts.
        """
        self._score = 0
        self._max_bricks = 0
        self._bricks_destroyed = 0