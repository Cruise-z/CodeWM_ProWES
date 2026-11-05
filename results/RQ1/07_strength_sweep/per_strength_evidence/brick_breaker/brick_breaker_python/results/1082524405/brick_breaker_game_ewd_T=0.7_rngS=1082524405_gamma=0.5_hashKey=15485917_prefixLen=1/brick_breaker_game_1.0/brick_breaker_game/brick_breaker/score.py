"""
Score tracking and win/loss conditions for the Brick Breaker game.

This module handles scoring logic and determines game end conditions
based on brick destruction and ball loss.
"""

from typing import List
from .brick import Brick


class Score:
    """
    Tracks the player's score and game state in the Brick Breaker game.
    
    This class manages score updates, win/loss conditions, and 
    game progress tracking.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score (int): The starting score (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        
    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks (List[Brick]): List of all bricks in the game
        """
        # Count destroyed bricks and update score
        destroyed_count = sum(1 for brick in bricks if brick.is_destroyed())
        if destroyed_count > self._bricks_destroyed:
            # Award points for each newly destroyed brick
            points_earned = (destroyed_count - self._bricks_destroyed) * 10
            self._score += points_earned
            self._bricks_destroyed = destroyed_count
            
    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score
        """
        return self._score
        
    def is_win(self, bricks: List[Brick]) -> bool:
        """
        Check if the player has won the game.
        
        A win occurs when all bricks have been destroyed.
        
        Args:
            bricks (List[Brick]): List of all bricks in the game
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return all(brick.is_destroyed() for brick in bricks)
        
    def is_loss(self, bricks: List[Brick]) -> bool:
        """
        Check if the player has lost the game.
        
        A loss occurs when all bricks have been destroyed.
        Note: This implementation assumes the game ends when all bricks are destroyed,
        which is typically the win condition. However, this method is included for completeness.
        
        Args:
            bricks (List[Brick]): List of all bricks in the game
            
        Returns:
            bool: True if the game should end in loss (currently always False in this implementation)
        """
        # In typical brick breaker games, loss happens when ball is missed,
        # which is handled elsewhere. This implementation focuses on win condition.
        return False