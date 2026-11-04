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

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score: The starting score for the game
        """
        self._score = initial_score
        self._max_score = 0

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
        # Calculate the maximum possible score
        self._max_score = sum(brick.points for brick in bricks if not brick.destroyed)
        
        # Update current score based on destroyed bricks
        self._score = sum(brick.points for brick in bricks if brick.destroyed)

    def is_game_won(self, bricks: List[Brick]) -> bool:
        """
        Check if the game has been won.
        
        A game is won when all bricks have been destroyed.
        
        Args:
            bricks: List of all bricks in the game
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return all(brick.destroyed for brick in bricks)

    def is_game_lost(self) -> bool:
        """
        Check if the game has been lost.
        
        For this simple implementation, the game is lost when the ball falls below 
        the paddle (not implemented here, would need ball position tracking).
        This method currently always returns False.
        
        Returns:
            bool: Always False in this basic implementation
        """
        # In a more complex implementation, this would check if the ball has fallen
        # below the paddle area. For now, we assume the game continues until all bricks
        # are destroyed.
        return False