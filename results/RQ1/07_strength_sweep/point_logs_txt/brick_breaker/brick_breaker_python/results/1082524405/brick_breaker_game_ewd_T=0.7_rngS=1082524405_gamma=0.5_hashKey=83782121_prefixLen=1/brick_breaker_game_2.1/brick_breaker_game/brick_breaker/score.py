"""
Score tracking and game end conditions for the Brick Breaker game.

This module handles the scoring system and determines when the game is won or lost.
"""

from typing import List
from .brick import Brick


class Score:
    """
    Manages the score and game end conditions for the Brick Breaker game.
    
    Tracks the player's score and determines if the game has been won or lost.
    """

    def __init__(self, initial_score: int = 0) -> None:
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
            The current score value
        """
        return self._score

    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks: List of all bricks in the game
        """
        # Count destroyed bricks and update score
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        new_destroyed_count = destroyed_count - self._bricks_destroyed
        
        if new_destroyed_count > 0:
            self._score += new_destroyed_count * 10
            self._bricks_destroyed = destroyed_count

    def is_win(self, bricks: List[Brick]) -> bool:
        """
        Check if the player has won the game.
        
        A win occurs when all bricks have been destroyed.
        
        Args:
            bricks: List of all bricks in the game
            
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return all(brick.destroyed for brick in bricks)

    def is_loss(self, bricks: List[Brick]) -> bool:
        """
        Check if the player has lost the game.
        
        For this implementation, loss condition is not explicitly defined
        since there's no lives system or ball loss mechanism.
        
        Args:
            bricks: List of all bricks in the game
            
        Returns:
            Always returns False for this basic implementation
        """
        # In this basic implementation, there's no loss condition
        # (no lives, no ball loss, etc.)
        return False