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
        self._max_bricks = 0
        self._bricks_destroyed = 0

    @property
    def value(self) -> int:
        """
        Get the current score value.

        Returns:
            The current score
        """
        return self._value

    @property
    def max_bricks(self) -> int:
        """
        Get the maximum number of bricks in the game.

        Returns:
            The total number of bricks
        """
        return self._max_bricks

    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed so far.

        Returns:
            The number of destroyed bricks
        """
        return self._bricks_destroyed

    def set_max_bricks(self, count: int) -> None:
        """
        Set the maximum number of bricks in the game.

        Args:
            count: Total number of bricks in the level
        """
        self._max_bricks = count

    def update(self, points: int) -> None:
        """
        Update the score by adding points.

        Args:
            points: Points to add to the current score
        """
        self._value += points

    def increment_bricks_destroyed(self) -> None:
        """
        Increment the count of destroyed bricks.
        """
        self._bricks_destroyed += 1

    def is_win(self) -> bool:
        """
        Check if the player has won the game.

        Returns:
            True if all bricks have been destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._max_bricks

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.

        Returns:
            True if the ball has gone below the paddle, False otherwise
        """
        # This method would typically check if the ball is below the paddle
        # Since we don't have access to the ball in this module,
        # we assume the game logic outside will handle loss conditions
        return False

    def reset(self, initial_value: int = 0) -> None:
        """
        Reset the score to initial value.

        Args:
            initial_value: Value to reset score to (default: 0)
        """
        self._value = initial_value
        self._bricks_destroyed = 0