"""
Score tracking and game end conditions for the brick breaker game.

This module defines the Score class which handles score updates,
win/loss conditions, and game state management.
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
        self._max_bricks = 0
        self._bricks_destroyed = 0

    @property
    def value(self) -> int:
        """
        Get the current score value.

        Returns:
            Current score value
        """
        return self._value

    def update(self, points: int) -> None:
        """
        Update the score by adding points.

        Args:
            points: Points to add to the current score
        """
        self._value += points

    def set_max_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the game.

        Args:
            count: Total number of bricks
        """
        self._max_bricks = count
        self._bricks_destroyed = 0

    def increment_destroyed_bricks(self) -> None:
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
            Always returns False for this implementation
        """
        # In a basic implementation, loss condition could be based on lives
        # For now, we'll assume the game continues until all bricks are destroyed
        return False

    def reset(self) -> None:
        """
        Reset the score to zero and clear brick counts.
        """
        self._value = 0
        self._max_bricks = 0
        self._bricks_destroyed = 0