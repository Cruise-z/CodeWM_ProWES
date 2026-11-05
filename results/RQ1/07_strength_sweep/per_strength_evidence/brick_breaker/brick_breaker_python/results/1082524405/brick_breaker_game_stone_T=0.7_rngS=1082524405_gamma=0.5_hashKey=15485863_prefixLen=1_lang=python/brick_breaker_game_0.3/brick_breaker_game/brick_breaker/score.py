"""
Score tracking and game end conditions for the Brick Breaker game.

This module manages the player's score and determines win/loss conditions
based on the number of bricks destroyed.
"""

from typing import List
from .brick import Brick


class Score:
    """
    Manages the game score and win/loss conditions.
    
    Tracks the player's score based on destroyed bricks and determines
    when the game should end (win or lose).
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score (int): Starting score, defaults to 0
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        
    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks (List[Brick]): List of all bricks in the game
        """
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        if destroyed_count > self._bricks_destroyed:
            # Award points for newly destroyed bricks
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
        
    def is_win(self, total_bricks: int) -> bool:
        """
        Check if the player has won the game.
        
        Args:
            total_bricks (int): Total number of bricks in the game
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= total_bricks
        
    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.
        
        For this implementation, loss condition is not defined in the design,
        but this method is provided for future extension.
        
        Returns:
            bool: Always returns False in this implementation
        """
        # Loss condition could be added here (e.g., ball falling below paddle)
        return False