"""
Score tracking and win/loss condition rules for the brick breaker game.

This module provides the Score class which manages the player's score
and determines game win/loss conditions based on brick destruction.
"""

import pygame
from typing import List, Optional


class Score:
    """
    Tracks the player's score and game state in the brick breaker game.
    
    The score is updated when bricks are destroyed, and win/loss conditions
    are checked based on the number of remaining bricks.
    """

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize a new Score instance.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._total_bricks = 0

    def update(self, bricks: List['Brick']) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks: List of brick objects to check for destruction
        """
        # Count destroyed bricks and update score
        destroyed_count = sum(1 for brick in bricks if brick.is_destroyed())
        
        # Only update if there are new destroyed bricks
        if destroyed_count > self._bricks_destroyed:
            # Award points for each destroyed brick (100 points per brick)
            points_earned = (destroyed_count - self._bricks_destroyed) * 100
            self._score += points_earned
            self._bricks_destroyed = destroyed_count

        # Update total bricks count if needed
        self._total_bricks = len(bricks)

    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            Current score value
        """
        return self._score

    def is_game_won(self, bricks: List['Brick']) -> bool:
        """
        Check if the player has won the game.
        
        A win occurs when all bricks have been destroyed.
        
        Args:
            bricks: List of brick objects to check
            
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return len(bricks) > 0 and all(brick.is_destroyed() for brick in bricks)

    def is_game_lost(self, ball_y: float, screen_height: float) -> bool:
        """
        Check if the player has lost the game.
        
        A loss occurs when the ball falls below the screen.
        
        Args:
            ball_y: Current y-coordinate of the ball
            screen_height: Height of the game screen
            
        Returns:
            True if ball has fallen below the screen, False otherwise
        """
        return ball_y > screen_height

    def reset(self) -> None:
        """
        Reset the score to initial values.
        """
        self._score = 0
        self._bricks_destroyed = 0
        self._total_bricks = 0