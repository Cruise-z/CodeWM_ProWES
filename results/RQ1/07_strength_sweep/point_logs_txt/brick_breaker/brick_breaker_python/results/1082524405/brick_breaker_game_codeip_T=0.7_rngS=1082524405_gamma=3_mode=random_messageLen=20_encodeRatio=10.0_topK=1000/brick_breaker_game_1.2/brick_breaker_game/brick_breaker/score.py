"""
Score management for the Brick Breaker game.

This module defines the Score class which handles the game's scoring system
and win/loss conditions.
"""

from typing import Optional


class Score:
    """
    Manages the score and game state in the Brick Breaker game.
    
    This class tracks the player's score and determines when the game
    has been won or lost based on the number of destroyed bricks.
    """

    def __init__(self, total_bricks: int = 0):
        """
        Initialize the Score with a total brick count.
        
        Args:
            total_bricks (int): Total number of bricks in the game.
        """
        self.total_bricks = total_bricks
        self.current_score = 0
        self.bricks_destroyed = 0

    def update(self, bricks_destroyed: int) -> None:
        """
        Update the score based on the number of bricks destroyed.
        
        Args:
            bricks_destroyed (int): Number of bricks destroyed in the last update.
        """
        self.bricks_destroyed += bricks_destroyed
        self.current_score += bricks_destroyed * 10

    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            bool: True if all bricks have been destroyed, False otherwise.
        """
        return self.bricks_destroyed >= self.total_bricks

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.
        
        Note: In this simplified version, loss condition is not explicitly defined
        as it would require tracking ball lives or other game state.
        This implementation assumes the game ends only when all bricks are destroyed.
        
        Returns:
            bool: Always returns False in this implementation.
        """
        return False

    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score.
        """
        return self.current_score

    def get_bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.
        
        Returns:
            int: Number of bricks destroyed so far.
        """
        return self.bricks_destroyed

    def reset(self) -> None:
        """
        Reset the score and brick destruction counter.
        """
        self.current_score = 0
        self.bricks_destroyed = 0