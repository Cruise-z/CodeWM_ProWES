"""
Score tracking and win/loss conditions for the brick breaker game.

This module defines the Score class responsible for managing the player's score
and determining game end conditions.
"""

from typing import List
from .brick import Brick


class Score:
    """
    Tracks the player's score and game state in the brick breaker game.
    
    The score increases when bricks are destroyed and determines whether
    the player has won or lost the game.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize the score tracker.
        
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
            bricks: List of all bricks in the game
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        
        # Update score if new bricks were destroyed
        if destroyed_count > self._bricks_destroyed:
            # Simple scoring: 10 points per brick
            self._score += (destroyed_count - self._bricks_destroyed) * 10
            self._bricks_destroyed = destroyed_count

    def is_win(self, bricks: List[Brick]) -> bool:
        """
        Check if the player has won the game.
        
        A win occurs when all bricks have been destroyed.
        
        Args:
            bricks: List of all bricks in the game
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return all(brick.destroyed for brick in bricks)

    def is_loss(self, bricks: List[Brick]) -> bool:
        """
        Check if the player has lost the game.
        
        For this implementation, loss condition is not defined in the design.
        This method can be extended if needed.
        
        Args:
            bricks: List of all bricks in the game
            
        Returns:
            bool: Always returns False for now
        """
        # Loss condition not specified in the design
        # Could be extended to check if ball falls below paddle
        return False