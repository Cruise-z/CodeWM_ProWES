"""
Score tracking and game rules for the Brick Breaker game.

This module defines the Score class which handles scoring logic,
win/loss conditions, and game state management.
"""

from typing import Optional


class Score:
    """
    Represents the score in the Brick Breaker game.
    
    This class tracks the player's score and determines game win/loss states.
    """

    def __init__(self, initial_value: int = 0) -> None:
        """
        Initialize a new Score instance.
        
        Args:
            initial_value: Initial score value (default: 0)
        """
        self._value = initial_value

    @property
    def value(self) -> int:
        """
        Get the current score value.
        
        Returns:
            The current score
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

    def is_winner(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """
        Check if the player has won the game.
        
        Args:
            bricks_destroyed: Number of bricks destroyed so far
            total_bricks: Total number of bricks in the game
            
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return bricks_destroyed >= total_bricks

    def is_loser(self, lives: int) -> bool:
        """
        Check if the player has lost the game.
        
        Args:
            lives: Current number of lives remaining
            
        Returns:
            True if no lives remain, False otherwise
        """
        return lives <= 0