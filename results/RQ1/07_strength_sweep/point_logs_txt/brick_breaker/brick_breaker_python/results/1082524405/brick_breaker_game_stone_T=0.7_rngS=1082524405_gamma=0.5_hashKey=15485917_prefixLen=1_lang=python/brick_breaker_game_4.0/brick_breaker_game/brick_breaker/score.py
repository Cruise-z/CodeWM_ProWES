"""
Score management for the brick breaker game.

This module defines the Score class which handles scoring logic,
win/loss conditions, and score tracking.
"""

import pygame
from typing import Optional


class Score:
    """Manages the score and game end conditions for the brick breaker game."""

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize the score manager.

        Args:
            initial_score: The starting score (default: 0)
        """
        self._score = initial_score
        self._lives = 3
        self._bricks_destroyed = 0
        self._total_bricks = 0

    @property
    def score(self) -> int:
        """
        Get the current score.

        Returns:
            The current score
        """
        return self._score

    @property
    def lives(self) -> int:
        """
        Get the remaining lives.

        Returns:
            The number of remaining lives
        """
        return self._lives

    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.

        Returns:
            The number of bricks destroyed
        """
        return self._bricks_destroyed

    @property
    def total_bricks(self) -> int:
        """
        Get the total number of bricks in the game.

        Returns:
            The total number of bricks
        """
        return self._total_bricks

    def update(self, bricks_destroyed: int, points_per_brick: int = 10) -> None:
        """
        Update the score based on destroyed bricks.

        Args:
            bricks_destroyed: Number of bricks destroyed in the current frame
            points_per_brick: Points awarded per brick (default: 10)
        """
        self._bricks_destroyed += bricks_destroyed
        self._score += bricks_destroyed * points_per_brick

    def lose_life(self) -> None:
        """
        Decrease the player's lives by one.
        """
        self._lives -= 1

    def reset_lives(self) -> None:
        """
        Reset the player's lives to the initial value.
        """
        self._lives = 3

    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the game.

        Args:
            count: Total number of bricks
        """
        self._total_bricks = count

    def is_game_over(self) -> bool:
        """
        Check if the game is over (no lives left).

        Returns:
            True if game is over, False otherwise
        """
        return self._lives <= 0

    def is_win(self) -> bool:
        """
        Check if the player has won (all bricks destroyed).

        Returns:
            True if player has won, False otherwise
        """
        return self._bricks_destroyed >= self._total_bricks

    def reset(self) -> None:
        """
        Reset the score, lives, and brick counts to initial values.
        """
        self._score = 0
        self._lives = 3
        self._bricks_destroyed = 0
        self._total_bricks = 0