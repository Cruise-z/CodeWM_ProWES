"""
Score tracking and game end conditions for the Brick Breaker game.

This module defines the Score class which handles scoring logic
and determines win/loss conditions.
"""

from typing import List


class Score:
    """
    Represents the score tracking system in the Brick Breaker game.
    
    This class manages the player's score and determines when the game
    has been won or lost based on brick destruction and ball loss.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize the score tracking system.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0

    @property
    def value(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score value
        """
        return self._score

    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.
        
        Returns:
            int: Number of bricks that have been destroyed
        """
        return self._bricks_destroyed

    def update(self, bricks: List['Brick']) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks: List of brick objects to check for destruction
        """
        # Count destroyed bricks and update score
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        self._bricks_destroyed = destroyed_count
        self._score = destroyed_count * 10  # 10 points per brick

    def is_win(self, total_bricks: int) -> bool:
        """
        Check if the player has won the game.
        
        A win occurs when all bricks have been destroyed.
        
        Args:
            total_bricks: Total number of bricks in the game
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= total_bricks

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