"""
Score tracking and game end conditions for the Brick Breaker game.

This module handles the scoring system and determines when the game is won or lost.
"""

from typing import List
from .brick import Brick


class Score:
    """
    Tracks the player's score and game state in the Brick Breaker game.
    
    This class manages the current score, checks for win/loss conditions,
    and provides methods to update the score when bricks are destroyed.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize the score tracker.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score

    @property
    def value(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score
        """
        return self._score

    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks: List of all bricks in the game
        """
        # Count destroyed bricks and add their points to the score
        destroyed_bricks = [brick for brick in bricks if brick.destroyed]
        points_to_add = sum(brick.points for brick in destroyed_bricks)
        self._score += points_to_add

    def is_game_won(self, bricks: List[Brick]) -> bool:
        """
        Check if all bricks have been destroyed (game won).
        
        Args:
            bricks: List of all bricks in the game
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return all(brick.destroyed for brick in bricks)

    def is_game_lost(self, bricks: List[Brick]) -> bool:
        """
        Check if the game is lost (no bricks left to destroy).
        
        Note: In this implementation, the game is considered lost only 
        when all bricks are destroyed, which would actually be a win condition.
        This method is included for completeness but may not be used in typical gameplay.
        
        Args:
            bricks: List of all bricks in the game
            
        Returns:
            bool: True if game is lost (no bricks remaining), False otherwise
        """
        return len(bricks) == 0