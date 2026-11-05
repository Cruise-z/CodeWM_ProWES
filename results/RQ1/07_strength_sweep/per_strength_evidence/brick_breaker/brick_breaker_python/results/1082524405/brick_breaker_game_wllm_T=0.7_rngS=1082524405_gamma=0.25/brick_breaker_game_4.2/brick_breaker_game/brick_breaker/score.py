"""
Score and win/loss rules for the Brick Breaker game.

This module defines the Score class which handles scoring logic,
win conditions, and loss conditions for the game.
"""

import pygame
from typing import List, Tuple


class Score:
    """Represents the score management system for the Brick Breaker game."""

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize the score with an optional starting value.

        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0

    @property
    def value(self) -> int:
        """
        Get the current score value.

        Returns:
            Current score as an integer
        """
        return self._score

    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.

        Returns:
            Number of bricks destroyed as an integer
        """
        return self._bricks_destroyed

    def update(self, bricks: List['Brick']) -> None:
        """
        Update the score based on destroyed bricks.

        Args:
            bricks: List of brick objects to check for destruction
        """
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        self._bricks_destroyed = destroyed_count
        self._score = self._bricks_destroyed * 10

    def is_win(self, total_bricks: int) -> bool:
        """
        Check if the player has won the game.

        Args:
            total_bricks: Total number of bricks in the game

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= total_bricks

    def is_loss(self, ball: 'Ball', screen_height: int) -> bool:
        """
        Check if the player has lost the game.

        Args:
            ball: The ball object to check
            screen_height: Height of the game screen

        Returns:
            True if ball has gone below the screen, False otherwise
        """
        return ball.rect.bottom >= screen_height