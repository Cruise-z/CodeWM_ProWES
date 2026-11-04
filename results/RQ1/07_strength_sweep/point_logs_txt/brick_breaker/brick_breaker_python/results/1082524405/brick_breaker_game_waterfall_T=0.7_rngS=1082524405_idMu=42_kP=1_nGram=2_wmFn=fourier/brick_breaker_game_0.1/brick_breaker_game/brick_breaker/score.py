"""
Score tracking and win/loss conditions for the Brick Breaker game.

This module provides the Score class which manages the player's score
and determines game win/loss states based on brick destruction.
"""

from typing import List
from .brick import Brick


class Score:
    """
    Manages the player's score and game state in the Brick Breaker game.
    
    Tracks points earned from destroying bricks and determines whether
    the player has won or lost the game.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score (int): Starting score, defaults to 0
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        
    @property
    def score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score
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
            bricks (List[Brick]): List of all bricks in the game
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        
        # Update score if bricks were destroyed since last update
        if destroyed_count > self._bricks_destroyed:
            # Award points for each destroyed brick
            points_earned = (destroyed_count - self._bricks_destroyed) * 10
            self._score += points_earned
            self._bricks_destroyed = destroyed_count
            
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
        
        This method would typically check if the ball has fallen below
        the paddle, but that logic is not implemented here as it's
        handled elsewhere in the game loop.
        
        Returns:
            bool: Always returns False in this implementation
        """
        # Placeholder for loss condition logic
        # In a full implementation, this might check if ball is below paddle
        return False