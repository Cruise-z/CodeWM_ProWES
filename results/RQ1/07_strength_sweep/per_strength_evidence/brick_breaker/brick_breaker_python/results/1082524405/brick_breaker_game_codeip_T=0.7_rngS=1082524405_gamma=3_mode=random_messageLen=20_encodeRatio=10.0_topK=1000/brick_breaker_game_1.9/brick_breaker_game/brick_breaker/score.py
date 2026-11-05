"""
Score tracking and game end conditions for the Brick Breaker game.

This module manages the player's score and determines win/loss conditions
based on the number of bricks destroyed.
"""

from typing import Optional


class Score:
    """
    Tracks the player's score and game state in the Brick Breaker game.
    
    The score increases when bricks are destroyed, and the game ends
    when all bricks are cleared or the ball is missed.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize the Score tracker with an optional starting score.
        
        Args:
            initial_score (int): The starting score value (default: 0).
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._total_bricks = 0
        
    def update(self, bricks_destroyed: int = 1) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks_destroyed (int): Number of bricks destroyed in the last action (default: 1).
        """
        self._bricks_destroyed += bricks_destroyed
        self._score += bricks_destroyed * 10  # Each brick gives 10 points
        
    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score value.
        """
        return self._score
        
    def get_bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed so far.
        
        Returns:
            int: Number of bricks destroyed.
        """
        return self._bricks_destroyed
        
    def set_total_bricks(self, total: int) -> None:
        """
        Set the total number of bricks in the level.
        
        Args:
            total (int): Total number of bricks in the level.
        """
        self._total_bricks = total
        
    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            bool: True if all bricks are destroyed, False otherwise.
        """
        return self._total_bricks > 0 and self._bricks_destroyed >= self._total_bricks
        
    def is_loss(self, ball_missed: bool) -> bool:
        """
        Check if the player has lost the game.
        
        Args:
            ball_missed (bool): Whether the ball was missed by the paddle.
            
        Returns:
            bool: True if the ball was missed, False otherwise.
        """
        return ball_missed
        
    def reset(self) -> None:
        """
        Reset the score and brick counters.
        """
        self._score = 0
        self._bricks_destroyed = 0
        self._total_bricks = 0