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
        
    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks (List[Brick]): List of all bricks in the game
        """
        # Count destroyed bricks and update score
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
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
        
        A player wins when all bricks have been destroyed.
        
        Args:
            bricks (List[Brick]): List of all bricks in the game
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return all(brick.destroyed for brick in bricks)
        
    def is_loss(self, bricks: List[Brick]) -> bool:
        """
        Check if the player has lost the game.
        
        A player loses when all bricks have been destroyed.
        Note: This implementation assumes loss condition is when no bricks remain
        and the ball has gone below the paddle. This would typically be handled
        elsewhere in the game loop.
        
        Args:
            bricks (List[Brick]): List of all bricks in the game
            
        Returns:
            bool: True if player has lost, False otherwise
        """
        # For this implementation, we'll assume loss is when no bricks remain
        # and the ball goes out of bounds. This logic would normally be in game.py
        # Return False here since actual loss detection depends on ball position
        # which isn't tracked in this class
        return False