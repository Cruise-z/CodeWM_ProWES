"""
Score tracking and game end conditions for the Brick Breaker game.

This module manages the player's score and determines win/loss conditions
based on the number of bricks destroyed.
"""

from typing import Optional


class Score:
    """
    Tracks the player's score and game state in the Brick Breaker game.
    
    The score increases when bricks are destroyed, and the game ends
    when all bricks are cleared or the ball is missed.
    """

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize the score tracker.
        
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

    def update(self, bricks_destroyed: int, points_per_brick: int = 10) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks_destroyed: Number of bricks destroyed in this update
            points_per_brick: Points awarded per brick (default: 10)
        """
        self._bricks_destroyed += bricks_destroyed
        self._score += bricks_destroyed * points_per_brick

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
            True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._total_bricks

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.
        
        This method should be called when the ball is missed.
        
        Returns:
            True if the game is lost, False otherwise
        """
        # For this implementation, we'll assume loss condition is handled elsewhere
        # This could be extended to track lives or ball misses
        return False

    def reset(self) -> None:
        """
        Reset the score to initial values.
        """
        self._score = 0
        self._bricks_destroyed = 0
        self._total_bricks = 0