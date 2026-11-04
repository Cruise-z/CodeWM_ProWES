"""
Score tracking and win/loss conditions for the Brick Breaker game.

This module provides the Score class which manages the player's score
and determines game win/loss conditions based on brick destruction.
"""

from typing import List
from .brick import Brick


class Score:
    """
    Manages the player's score and game win/loss conditions.
    
    The Score class tracks points earned by destroying bricks and
    determines when the player has won or lost the game.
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
        destroyed_count = sum(1 for brick in bricks if brick.is_destroyed())
        self._bricks_destroyed = destroyed_count
        self._score = self._bricks_destroyed * 10  # 10 points per brick
        
    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score
        """
        return self._score
        
    def get_bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.
        
        Returns:
            int: Number of bricks destroyed
        """
        return self._bricks_destroyed
        
    def is_win(self, total_bricks: int) -> bool:
        """
        Check if the player has won the game.
        
        A player wins when all bricks have been destroyed.
        
        Args:
            total_bricks (int): Total number of bricks in the game
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= total_bricks
        
    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.
        
        For this implementation, loss condition is not defined yet,
        but this method is provided for future extension.
        
        Returns:
            bool: Always returns False in current implementation
        """
        # Placeholder for potential loss conditions (e.g., ball falling off screen)
        return False