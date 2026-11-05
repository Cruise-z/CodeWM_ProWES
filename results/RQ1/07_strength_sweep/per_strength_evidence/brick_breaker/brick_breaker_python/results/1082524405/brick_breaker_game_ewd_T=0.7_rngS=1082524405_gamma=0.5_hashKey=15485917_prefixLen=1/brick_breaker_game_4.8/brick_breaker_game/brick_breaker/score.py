"""
Score tracking and win/loss conditions for the brick breaker game.

This module handles scoring logic, including points for destroying bricks
and determining game over/win conditions based on brick destruction.
"""

import pygame
from typing import List, Optional


class Score:
    """
    Tracks the player's score and game state in the brick breaker game.
    
    This class manages the score accumulation, win/loss conditions,
    and provides methods to update the score based on game events.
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

    @property
    def score(self) -> int:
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
            Number of bricks that have been destroyed
        """
        return self._bricks_destroyed

    @property
    def total_bricks(self) -> int:
        """
        Get the total number of bricks in the game.
        
        Returns:
            Total number of bricks in the game
        """
        return self._total_bricks

    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the game.
        
        Args:
            count: Total number of bricks to track
        """
        self._total_bricks = count

    def update(self, points: int = 10) -> None:
        """
        Update the score by adding the specified points.
        
        Args:
            points: Points to add to the score (default: 10)
        """
        self._score += points

    def increment_bricks_destroyed(self) -> None:
        """
        Increment the count of destroyed bricks.
        """
        self._bricks_destroyed += 1

    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        A win occurs when all bricks have been destroyed.
        
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return self._total_bricks > 0 and self._bricks_destroyed >= self._total_bricks

    def is_loss(self, ball_y: float, screen_height: int) -> bool:
        """
        Check if the player has lost the game.
        
        A loss occurs when the ball falls below the screen.
        
        Args:
            ball_y: Current y-coordinate of the ball
            screen_height: Height of the game screen
            
        Returns:
            True if the ball has fallen below the screen, False otherwise
        """
        return ball_y > screen_height

    def reset(self) -> None:
        """
        Reset the score and brick counts to initial values.
        """
        self._score = 0
        self._bricks_destroyed = 0
        self._total_bricks = 0