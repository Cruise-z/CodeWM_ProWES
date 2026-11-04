"""
Score management for the brick breaker game.

This module defines the Score class which handles the player's score
tracking, updating, and win/loss conditions.
"""

from typing import Optional


class Score:
    """
    Represents the score in the brick breaker game.
    
    Tracks the player's score and determines win/loss conditions.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize the score with an optional starting value.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0

    @property
    def value(self) -> int:
        """
        Get the current score value.
        
        Returns:
            int: The current score
        """
        return self._score

    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.
        
        Returns:
            int: Number of bricks destroyed
        """
        return self._bricks_destroyed

    def update(self, points: int = 10) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: Points to add to the score (default: 10)
        """
        self._score += points
        self._bricks_destroyed += 1

    def is_win(self, total_bricks: int) -> bool:
        """
        Check if the player has won the game.
        
        A win occurs when all bricks have been destroyed.
        
        Args:
            total_bricks: Total number of bricks in the game
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= total_bricks

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.
        
        A loss occurs when the ball falls below the screen.
        
        Returns:
            bool: Always returns False in this implementation
        """
        # In this simplified version, we don't track ball falling
        # A more complete implementation might track ball position
        return False