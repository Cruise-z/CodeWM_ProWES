"""
Score tracking and win/loss conditions for the brick breaker game.

This module provides the Score class which manages the player's score
and determines game over conditions.
"""

from typing import List


class Score:
    """
    Tracks the player's score and game state in the brick breaker game.
    
    This class manages scoring for destroyed bricks and determines
    when the player wins or loses the game.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new score tracker.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._total_bricks = 0

    @property
    def value(self) -> int:
        """
        Get the current score.
        
        Returns:
            Current score value
        """
        return self._score

    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.
        
        Returns:
            Number of bricks destroyed
        """
        return self._bricks_destroyed

    @property
    def total_bricks(self) -> int:
        """
        Get the total number of bricks in the game.
        
        Returns:
            Total number of bricks
        """
        return self._total_bricks

    def update(self, bricks: List['Brick']) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks: List of all bricks in the game
        """
        # Count destroyed bricks and calculate score
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        self._bricks_destroyed = destroyed_count
        
        # Calculate score based on points from destroyed bricks
        self._score = sum(brick.points for brick in bricks if brick.destroyed)

    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the game.
        
        Args:
            count: Total number of bricks
        """
        self._total_bricks = count

    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            True if all bricks have been destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._total_bricks

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.
        
        Note: This implementation assumes loss condition is handled elsewhere
        (e.g., ball going below paddle). This method returns False as default.
        
        Returns:
            Always returns False in this basic implementation
        """
        return False