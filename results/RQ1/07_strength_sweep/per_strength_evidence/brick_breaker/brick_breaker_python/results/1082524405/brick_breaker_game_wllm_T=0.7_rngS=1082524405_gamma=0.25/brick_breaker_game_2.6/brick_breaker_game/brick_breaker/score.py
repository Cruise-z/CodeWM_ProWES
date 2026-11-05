"""
Score and win/loss rules for the Brick Breaker game.

This module defines the Score class which handles scoring logic,
checking win/lose conditions, and managing the game state based on
brick destruction and ball loss.
"""

import pygame
from typing import List, Tuple


class Score:
    """Manages the score and game state in the Brick Breaker game."""

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize the score manager.

        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._max_bricks = 0

    @property
    def score(self) -> int:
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

    def update(self, bricks: List['Brick']) -> None:
        """
        Update the score based on destroyed bricks.

        Args:
            bricks: List of all bricks in the game
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        
        # Update bricks destroyed count
        self._bricks_destroyed = destroyed_count
        
        # Update score (10 points per brick)
        self._score = destroyed_count * 10

    def is_win(self) -> bool:
        """
        Check if the player has won the game.

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._max_bricks and self._max_bricks > 0

    def is_lose(self, ball: 'Ball', screen_height: int) -> bool:
        """
        Check if the player has lost the game.

        Args:
            ball: The ball object
            screen_height: Height of the game screen

        Returns:
            True if ball has gone below the screen, False otherwise
        """
        return ball.rect.bottom >= screen_height

    def reset(self) -> None:
        """
        Reset the score and brick count.
        """
        self._score = 0
        self._bricks_destroyed = 0
        self._max_bricks = 0