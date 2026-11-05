"""
Score tracking logic for the Brick Breaker game.

This module provides the Score class which handles scoring and
determining win/lose conditions based on the number of bricks destroyed.
"""

from typing import Optional


class Score:
    """
    Represents the score in the Brick Breaker game.
    
    Tracks the player's score and determines game win/lose conditions.
    """

    def __init__(self, initial_value: int = 0) -> None:
        """
        Initialize a new score tracker.
        
        Args:
            initial_value: Initial score value (default: 0)
        """
        self._value = initial_value

    @property
    def value(self) -> int:
        """
        Get the current score value.
        
        Returns:
            Current score value
        """
        return self._value

    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: Points to add to the current score
        """
        self._value += points

    def reset(self) -> None:
        """
        Reset the score to zero.
        """
        self._value = 0

    def is_win(self, total_bricks: int) -> bool:
        """
        Check if the player has won the game.
        
        A win occurs when all bricks have been destroyed.
        
        Args:
            total_bricks: Total number of bricks in the game
            
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        # Assuming we track destroyed bricks separately
        # For now, we'll consider it a win when score reaches a threshold
        # This would need to be enhanced with actual brick tracking
        return self._value >= total_bricks * 10  # Simple win condition

    def is_lose(self, lives: int) -> bool:
        """
        Check if the player has lost the game.
        
        A lose occurs when the player runs out of lives.
        
        Args:
            lives: Number of remaining lives
            
        Returns:
            True if no lives remain, False otherwise
        """
        return lives <= 0