"""
Score tracking and win/loss conditions for the Brick Breaker game.

This module provides the Score class which manages the player's score
and determines game over conditions based on brick destruction.
"""

from typing import List
from .brick import Brick


class Score:
    """
    Manages the player's score and game state in the Brick Breaker game.
    
    Tracks points earned from destroying bricks and determines when the
    player has won or lost the game.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new Score instance.
        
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
        # Count destroyed bricks and add their points to the score
        for brick in bricks:
            if brick.destroyed:
                self._score += brick.points

    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            The current score value
        """
        return self._score

    def is_game_won(self, bricks: List[Brick]) -> bool:
        """
        Check if the player has won the game.
        
        A player wins when all bricks have been destroyed.
        
        Args:
            bricks: List of all bricks in the game
            
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return all(brick.destroyed for brick in bricks)

    def is_game_lost(self, bricks: List[Brick]) -> bool:
        """
        Check if the player has lost the game.
        
        For this implementation, the player loses if they miss the ball,
        but since that condition isn't tracked in this class, we'll assume
        the game continues until all bricks are destroyed.
        
        Args:
            bricks: List of all bricks in the game
            
        Returns:
            Always returns False for this simplified implementation
        """
        # In a more complex game, this would check if the ball was missed
        # For now, we assume the game continues until all bricks are destroyed
        return False