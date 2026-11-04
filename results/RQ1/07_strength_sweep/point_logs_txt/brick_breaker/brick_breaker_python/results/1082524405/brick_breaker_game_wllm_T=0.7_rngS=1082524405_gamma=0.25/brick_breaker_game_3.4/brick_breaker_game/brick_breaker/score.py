"""
Score tracking and game state management for the Brick Breaker game.

This module handles the scoring system, win/lose conditions,
and game state management based on the game progress.
"""

from typing import List


class Score:
    """Tracks the player's score and game state in the Brick Breaker game."""

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize the score tracker.

        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._max_bricks = 0

    @property
    def value(self) -> int:
        """
        Get the current score.

        Returns:
            The current score value
        """
        return self._score

    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.

        Returns:
            Number of bricks destroyed so far
        """
        return self._bricks_destroyed

    @property
    def max_bricks(self) -> int:
        """
        Get the total number of bricks in the game.

        Returns:
            Total number of bricks
        """
        return self._max_bricks

    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the game.

        Args:
            count: Total number of bricks
        """
        self._max_bricks = count

    def update(self, bricks_destroyed: int) -> None:
        """
        Update the score based on destroyed bricks.

        Args:
            bricks_destroyed: Number of bricks destroyed in the current frame
        """
        self._bricks_destroyed += bricks_destroyed
        # Award points for each brick destroyed (10 points per brick)
        self._score += bricks_destroyed * 10

    def is_win(self) -> bool:
        """
        Check if the player has won the game.

        Returns:
            True if all bricks have been destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._max_bricks

    def is_lose(self) -> bool:
        """
        Check if the player has lost the game.

        Returns:
            True if no lives remain (always False in this implementation),
            False otherwise
        """
        # This implementation doesn't track lives, so always return False
        return False

    def reset(self) -> None:
        """
        Reset the score and game state.
        """
        self._score = 0
        self._bricks_destroyed = 0
        self._max_bricks = 0