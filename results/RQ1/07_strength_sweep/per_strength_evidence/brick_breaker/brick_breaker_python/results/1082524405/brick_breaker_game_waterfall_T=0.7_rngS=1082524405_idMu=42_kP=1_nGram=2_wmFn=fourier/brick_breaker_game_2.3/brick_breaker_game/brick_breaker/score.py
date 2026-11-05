"""
Score tracking and win/loss rules for the brick breaker game.

This module defines the Score class which handles the scoring system
and determines game over conditions.
"""

from typing import List


class Score:
    """Represents the score tracking system for the brick breaker game."""

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize the score tracker.

        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._lives = 3

    @property
    def value(self) -> int:
        """
        Get the current score.

        Returns:
            Current score value
        """
        return self._score

    @property
    def lives(self) -> int:
        """
        Get the number of remaining lives.

        Returns:
            Number of lives remaining
        """
        return self._lives

    def update(self, points: int = 10) -> None:
        """
        Update the score by adding points.

        Args:
            points: Points to add to the score (default: 10)
        """
        self._score += points

    def lose_life(self) -> None:
        """
        Decrease the number of lives by one.
        """
        self._lives -= 1

    def is_game_over(self) -> bool:
        """
        Check if the game is over (no lives remaining).

        Returns:
            True if game is over, False otherwise
        """
        return self._lives <= 0

    def is_win(self, bricks: List['Brick']) -> bool:
        """
        Check if the player has won (all bricks destroyed).

        Args:
            bricks: List of all bricks in the game

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return all(brick.destroyed for brick in bricks)