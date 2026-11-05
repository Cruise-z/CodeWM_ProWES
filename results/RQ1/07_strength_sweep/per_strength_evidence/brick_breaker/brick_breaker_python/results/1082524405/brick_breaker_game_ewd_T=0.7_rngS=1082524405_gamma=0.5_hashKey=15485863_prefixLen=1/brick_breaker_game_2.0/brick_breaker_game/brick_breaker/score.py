"""
Score tracking and win/loss conditions for the brick breaker game.

This module defines the Score class which handles scoring points
and determining game win/loss conditions.
"""

from typing import List


class Score:
    """
    Represents the score tracking system in the brick breaker game.
    
    The score keeps track of points earned by destroying bricks and
    determines when the player wins or loses the game.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new score tracker.

        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0

    @property
    def value(self) -> int:
        """
        Get the current score.

        Returns:
            Current score value
        """
        return self._score

    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.

        Returns:
            Number of bricks destroyed
        """
        return self._bricks_destroyed

    def update(self, points: int = 10) -> None:
        """
        Update the score by adding points.

        Args:
            points: Points to add to the score (default: 10)
        """
        self._score += points
        self._bricks_destroyed += 1

    def is_win(self, total_bricks: int) -> bool:
        """
        Check if the player has won the game.

        Args:
            total_bricks: Total number of bricks in the game

        Returns:
            True if all bricks have been destroyed, False otherwise
        """
        return self._bricks_destroyed >= total_bricks

    def is_loss(self, lives: int) -> bool:
        """
        Check if the player has lost the game.

        Args:
            lives: Current number of lives remaining

        Returns:
            True if no lives remain, False otherwise
        """
        return lives <= 0