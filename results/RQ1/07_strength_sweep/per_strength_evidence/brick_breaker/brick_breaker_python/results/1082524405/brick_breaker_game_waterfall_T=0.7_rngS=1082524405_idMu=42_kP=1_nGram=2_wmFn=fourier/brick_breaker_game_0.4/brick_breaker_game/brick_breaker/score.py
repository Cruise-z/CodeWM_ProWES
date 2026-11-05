"""
Score management for the Brick Breaker game.

This module defines the Score class which handles the player's score
and determines win/loss conditions.
"""

from typing import List


class Score:
    """
    Manages the score and game state for the Brick Breaker game.
    
    Tracks points earned from destroying bricks and determines
    when the player wins or loses the game.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._total_bricks = 0

    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: Points to add to the current score
        """
        self._score += points

    def increment_bricks_destroyed(self) -> None:
        """
        Increment the count of destroyed bricks.
        """
        self._bricks_destroyed += 1

    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the game.
        
        Args:
            count: Total number of bricks
        """
        self._total_bricks = count

    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: Current score
        """
        return self._score

    def get_bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.
        
        Returns:
            int: Number of bricks destroyed
        """
        return self._bricks_destroyed

    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._total_bricks

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.
        
        Note: This implementation assumes loss condition is not based on lives,
        but could be extended to include lives tracking.
        
        Returns:
            bool: Always returns False in this basic implementation
        """
        # Basic implementation - no loss condition defined
        # Could be extended to track lives or ball losses
        return False