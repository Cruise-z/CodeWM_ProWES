"""
Score tracking and win/loss conditions for the brick breaker game.

This module provides the Score class which handles scoring logic,
win conditions, and loss conditions for the brick breaker game.
"""

import pygame
from typing import List, Optional


class Score:
    """Tracks the player's score and game status in the brick breaker game."""

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize the score tracker.

        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._lives = 3
        self._game_over = False
        self._win = False

    @property
    def score(self) -> int:
        """
        Get the current score.

        Returns:
            Current score value
        """
        return self._score

    @property
    def lives(self) -> int:
        """
        Get the remaining lives.

        Returns:
            Remaining lives count
        """
        return self._lives

    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.

        Returns:
            True if game is over, False otherwise
        """
        return self._game_over

    @property
    def win(self) -> bool:
        """
        Check if the player has won.

        Returns:
            True if player has won, False otherwise
        """
        return self._win

    def update(self, bricks_destroyed: int) -> None:
        """
        Update the score based on destroyed bricks.

        Args:
            bricks_destroyed: Number of bricks destroyed in the last frame
        """
        self._score += bricks_destroyed * 10

    def lose_life(self) -> None:
        """
        Decrease remaining lives by one.
        """
        self._lives -= 1
        if self._lives <= 0:
            self._game_over = True

    def check_win_condition(self, total_bricks: int, destroyed_bricks: int) -> bool:
        """
        Check if the player has won the game.

        Args:
            total_bricks: Total number of bricks in the level
            destroyed_bricks: Number of bricks already destroyed

        Returns:
            True if player has won, False otherwise
        """
        if destroyed_bricks >= total_bricks and total_bricks > 0:
            self._win = True
            return True
        return False

    def reset(self) -> None:
        """
        Reset the score, lives, and game status to initial values.
        """
        self._score = 0
        self._lives = 3
        self._game_over = False
        self._win = False