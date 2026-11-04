"""
Score tracking and win/loss conditions for the brick breaker game.

This module manages the game score and determines win/loss conditions
based on brick destruction and ball loss.
"""

from typing import List
from .brick import Brick


class Score:
    """
    Manages the score and game state in the brick breaker game.
    
    Tracks points earned from destroying bricks and determines
    win/loss conditions based on remaining bricks and lives.
    """
    
    def __init__(self, initial_score: int = 0, points_per_brick: int = 10):
        """
        Initialize the score manager.
        
        Args:
            initial_score: Starting score value (default: 0)
            points_per_brick: Points awarded per destroyed brick (default: 10)
        """
        self._score = initial_score
        self._points_per_brick = points_per_brick
        self._bricks_destroyed = 0
        
    @property
    def value(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: Current score value
        """
        return self._score
        
    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.
        
        Returns:
            int: Number of bricks destroyed
        """
        return self._bricks_destroyed
        
    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks: List of all bricks in the game
        """
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        if destroyed_count > self._bricks_destroyed:
            # Calculate new points earned since last update
            new_points = (destroyed_count - self._bricks_destroyed) * self._points_per_brick
            self._score += new_points
            self._bricks_destroyed = destroyed_count
            
    def is_win(self, bricks: List[Brick]) -> bool:
        """
        Check if the player has won the game.
        
        A win occurs when all bricks have been destroyed.
        
        Args:
            bricks: List of all bricks in the game
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return all(brick.destroyed for brick in bricks)
        
    def is_loss(self, lives: int) -> bool:
        """
        Check if the player has lost the game.
        
        A loss occurs when the player runs out of lives.
        
        Args:
            lives: Current number of lives remaining
            
        Returns:
            bool: True if no lives remain, False otherwise
        """
        return lives <= 0