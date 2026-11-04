"""
Score tracking and game end conditions for the Brick Breaker game.

This module manages the player's score and determines win/loss conditions
based on the number of bricks destroyed.
"""

from typing import List
from .brick import Brick


class Score:
    """
    Manages the player's score and game end conditions.
    
    Tracks the current score and determines when the player wins
    by destroying all bricks.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize the score tracker.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score

    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks: List of all bricks in the game
        """
        # Count destroyed bricks and update score
        destroyed_count = sum(1 for brick in bricks if brick.is_destroyed())
        self._score = destroyed_count * 10  # 10 points per brick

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
        
        A player wins when all bricks are destroyed.
        
        Args:
            bricks: List of all bricks in the game
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return len(bricks) > 0 and all(brick.is_destroyed() for brick in bricks)

    def is_loss(self, bricks: List[Brick]) -> bool:
        """
        Check if the player has lost the game.
        
        A player loses when no bricks remain but the game continues.
        This is a placeholder for future loss conditions (e.g., ball falling).
        
        Args:
            bricks: List of all bricks in the game
            
        Returns:
            bool: True if player has lost, False otherwise
        """
        # For now, we only check win condition
        # Loss condition could be added later (e.g., ball falling below paddle)
        return False