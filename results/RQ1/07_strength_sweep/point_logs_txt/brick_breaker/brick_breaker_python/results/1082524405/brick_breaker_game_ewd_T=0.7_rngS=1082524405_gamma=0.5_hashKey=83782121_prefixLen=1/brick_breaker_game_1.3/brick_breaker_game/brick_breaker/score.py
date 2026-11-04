"""
Score tracking and game end conditions for the Brick Breaker game.

This module handles scoring logic and determines when the game is won or lost.
"""

from typing import List
from .brick import Brick


class Score:
    """
    Manages the player's score and game end conditions.
    
    This class tracks the current score and determines if the player has
    won or lost the game based on brick destruction and ball life.
    """

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize a new Score instance.
        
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
            The current score value
        """
        return self._score

    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.
        
        Returns:
            Number of bricks that have been destroyed
        """
        return self._bricks_destroyed

    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks: List of all bricks in the game
        """
        # Count destroyed bricks and update score
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        if destroyed_count > self._bricks_destroyed:
            # Award points for each newly destroyed brick
            self._score += (destroyed_count - self._bricks_destroyed) * 10
            self._bricks_destroyed = destroyed_count

    def is_win(self, total_bricks: int) -> bool:
        """
        Check if the player has won the game.
        
        A player wins when all bricks are destroyed.
        
        Args:
            total_bricks: Total number of bricks in the game
            
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= total_bricks

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.
        
        For now, this always returns False since there's no ball life mechanism.
        This could be extended in the future to track ball lives.
        
        Returns:
            True if the player has lost, False otherwise
        """
        # Currently, there's no loss condition implemented
        # This could be extended to track ball lives
        return False