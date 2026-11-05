"""
Score tracking and win/loss conditions for the Brick Breaker game.

This module provides the Score class which manages the player's score
and determines game win/loss conditions based on brick destruction.
"""

from typing import List
from .brick import Brick


class Score:
    """
    Manages the player's score and game state in the Brick Breaker game.
    
    Tracks points earned from destroying bricks and determines whether
    the player has won or lost the game.
    """

    def __init__(self, bricks: List[Brick]):
        """
        Initialize a new Score instance.
        
        Args:
            bricks (List[Brick]): List of bricks in the game
        """
        self._bricks = bricks
        self._points = 0
        self._max_points = len(bricks) * 100  # Each brick is worth 100 points
        
    def update(self) -> None:
        """
        Update the score based on destroyed bricks.
        
        This method checks all bricks and awards points for each destroyed brick.
        """
        for brick in self._bricks:
            if brick.destroyed:
                self._points += 100
                
    def get_points(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score
        """
        return self._points
        
    def get_max_points(self) -> int:
        """
        Get the maximum possible score.
        
        Returns:
            int: The maximum score achievable
        """
        return self._max_points
        
    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        A player wins when all bricks have been destroyed.
        
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return all(brick.destroyed for brick in self._bricks)
        
    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.
        
        A player loses when the ball falls below the paddle.
        This method is a placeholder and would need to be implemented
        based on game state tracking.
        
        Returns:
            bool: False as loss condition is not implemented in this module
        """
        # Loss condition would typically check if ball is below paddle
        # This is a placeholder as the actual implementation depends on game state
        return False