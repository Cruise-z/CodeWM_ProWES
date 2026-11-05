"""
Score tracking and game end conditions for the Brick Breaker game.

This module provides the Score class to manage the player's score
and determine win/loss conditions.
"""

from typing import Optional


class Score:
    """
    Manages the player's score and game end conditions.
    
    Tracks points earned from destroying bricks and determines
    when the game is won or lost.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize the score tracker.
        
        Args:
            initial_score (int): Starting score value (default: 0).
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._max_bricks = 0

    @property
    def value(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score.
        """
        return self._score

    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.
        
        Returns:
            int: Number of bricks destroyed.
        """
        return self._bricks_destroyed

    def update(self, bricks_destroyed: int = 1, points_per_brick: int = 10) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks_destroyed (int): Number of bricks destroyed in this update (default: 1).
            points_per_brick (int): Points awarded per brick (default: 10).
        """
        self._bricks_destroyed += bricks_destroyed
        self._score += bricks_destroyed * points_per_brick

    def set_total_bricks(self, total_bricks: int) -> None:
        """
        Set the total number of bricks in the level.
        
        Args:
            total_bricks (int): Total number of bricks to be destroyed.
        """
        self._max_bricks = total_bricks

    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            bool: True if all bricks are destroyed, False otherwise.
        """
        return self._max_bricks > 0 and self._bricks_destroyed >= self._max_bricks

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.
        
        Note: This implementation assumes loss condition is handled elsewhere
        (e.g., when ball goes below paddle).
        
        Returns:
            bool: Always returns False in this basic implementation.
        """
        # In a more complex implementation, this might check lives or other conditions
        return False