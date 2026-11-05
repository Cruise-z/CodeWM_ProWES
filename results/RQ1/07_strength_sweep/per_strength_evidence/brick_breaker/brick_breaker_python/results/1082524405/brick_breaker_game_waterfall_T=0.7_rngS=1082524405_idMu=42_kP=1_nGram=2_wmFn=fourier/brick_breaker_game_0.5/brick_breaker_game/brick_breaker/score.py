"""
Score management for the Brick Breaker game.

This module defines the Score class which handles the player's score
and determines win/loss conditions.
"""

from typing import List


class Score:
    """
    Represents the score in the Brick Breaker game.
    
    Keeps track of the player's score and determines if the player has won
    or lost based on the number of destroyed bricks.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score: Initial score value (default: 0)
        """
        self._current_score = initial_score
        self._bricks_destroyed = 0
        self._total_bricks = 0

    def update(self, points: int, bricks_destroyed: int = 1) -> None:
        """
        Update the score and track destroyed bricks.
        
        Args:
            points: Points to add to the current score
            bricks_destroyed: Number of bricks destroyed in this update (default: 1)
        """
        self._current_score += points
        self._bricks_destroyed += bricks_destroyed

    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score
        """
        return self._current_score

    def set_total_bricks(self, total: int) -> None:
        """
        Set the total number of bricks in the game.
        
        Args:
            total: Total number of bricks
        """
        self._total_bricks = total

    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            bool: True if all bricks have been destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._total_bricks

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.
        
        Note: This implementation assumes loss condition is not based on lives,
        but could be extended if needed.
        
        Returns:
            bool: Always returns False in this basic implementation
        """
        # Basic implementation - no loss condition
        # Could be extended to check for lives or other conditions
        return False