"""
Score tracking and win/loss conditions for the brick breaker game.

This module handles the scoring system and determines game end conditions
based on brick destruction and ball loss.
"""

from typing import Optional


class Score:
    """Tracks the player's score and game state in the brick breaker game."""

    def __init__(self, initial_score: int = 0):
        """
        Initialize the score tracker.

        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._max_bricks = 0

    def update(self, points: int = 10) -> None:
        """
        Update the score by adding points.

        Args:
            points: Points to add to the score (default: 10)
        """
        self._score += points

    def increment_bricks_destroyed(self) -> None:
        """
        Increment the count of destroyed bricks.
        """
        self._bricks_destroyed += 1

    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the game.

        Args:
            count: Total number of bricks
        """
        self._max_bricks = count

    def get_score(self) -> int:
        """
        Get the current score.

        Returns:
            Current score value
        """
        return self._score

    def get_bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed so far.

        Returns:
            Number of destroyed bricks
        """
        return self._bricks_destroyed

    def is_win(self) -> bool:
        """
        Check if the player has won the game.

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return self._max_bricks > 0 and self._bricks_destroyed >= self._max_bricks

    def is_loss(self, balls_remaining: int) -> bool:
        """
        Check if the player has lost the game.

        Args:
            balls_remaining: Number of balls left in the game

        Returns:
            True if no balls remain, False otherwise
        """
        return balls_remaining <= 0

    def reset(self) -> None:
        """
        Reset the score and brick counts.
        """
        self._score = 0
        self._bricks_destroyed = 0
        self._max_bricks = 0