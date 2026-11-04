"""
Score tracking and win/loss conditions for the Brick Breaker game.

This module manages the player's score and determines game win/loss states
based on the number of bricks destroyed.
"""

from typing import List
from .brick import Brick


class Score:
    """
    Manages the player's score and game state in the Brick Breaker game.
    
    Tracks points earned from destroying bricks and determines when the player
    has won or lost the game.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score (int): Starting score, defaults to 0
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._total_bricks = 0
        
    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks (List[Brick]): List of all bricks in the game
        """
        # Count destroyed bricks and update score
        destroyed_count = sum(1 for brick in bricks if brick.is_destroyed())
        if destroyed_count > self._bricks_destroyed:
            # Award points for newly destroyed bricks
            points_earned = (destroyed_count - self._bricks_destroyed) * 10
            self._score += points_earned
            self._bricks_destroyed = destroyed_count
            
    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: Current score
        """
        return self._score
        
    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the game.
        
        Args:
            count (int): Total number of bricks
        """
        self._total_bricks = count
        
    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            bool: True if all bricks have been destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._total_bricks
        
    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.
        
        Note: In this simplified version, loss condition is not implemented.
        A full implementation might check if the ball falls below the paddle.
        
        Returns:
            bool: Always returns False in this basic implementation
        """
        # For now, we only track win condition
        # A more complete implementation would check if ball is lost
        return False