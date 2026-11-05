"""
Score tracking and game end conditions for the Brick Breaker game.

This module defines the Score class which handles scoring logic,
win/loss conditions, and game state management based on the player's progress.
"""

import pygame
from typing import Tuple


class Score:
    """
    Represents the scoring system in the Brick Breaker game.
    
    This class tracks the player's score, lives, and determines game end conditions.
    """

    def __init__(self, initial_score: int = 0, initial_lives: int = 3) -> None:
        """
        Initialize the score system with initial values.
        
        Args:
            initial_score: Starting score (default: 0)
            initial_lives: Starting number of lives (default: 3)
        """
        self._score = initial_score
        self._lives = initial_lives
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
    def lives(self) -> int:
        """
        Get the remaining lives.
        
        Returns:
            Remaining lives count
        """
        return self._lives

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
        Get the maximum number of bricks in the level.
        
        Returns:
            Total number of bricks in the level
        """
        return self._max_bricks

    def update(self, brick_destroyed: bool = False, brick_points: int = 10) -> None:
        """
        Update the score based on game events.
        
        Args:
            brick_destroyed: Whether a brick was destroyed (default: False)
            brick_points: Points awarded per brick (default: 10)
        """
        if brick_destroyed:
            self._score += brick_points
            self._bricks_destroyed += 1

    def lose_life(self) -> None:
        """
        Decrease the player's lives by one.
        
        This method should be called when the ball goes below the paddle.
        """
        self._lives -= 1

    def set_max_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the level.
        
        Args:
            count: Total number of bricks in the level
        """
        self._max_bricks = count

    def is_game_won(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._max_bricks

    def is_game_over(self) -> bool:
        """
        Check if the game is over (no lives remaining).
        
        Returns:
            True if no lives remain, False otherwise
        """
        return self._lives <= 0

    def reset(self, initial_score: int = 0, initial_lives: int = 3) -> None:
        """
        Reset the score and game state to initial values.
        
        Args:
            initial_score: Starting score (default: 0)
            initial_lives: Starting number of lives (default: 3)
        """
        self._score = initial_score
        self._lives = initial_lives
        self._bricks_destroyed = 0
        self._max_bricks = 0