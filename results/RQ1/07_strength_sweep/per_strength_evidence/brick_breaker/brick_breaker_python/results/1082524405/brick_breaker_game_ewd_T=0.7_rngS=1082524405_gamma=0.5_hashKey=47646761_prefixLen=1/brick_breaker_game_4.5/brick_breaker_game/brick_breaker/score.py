"""
Score module for the Brick Breaker game.

This module defines the Score class which handles the player's score
tracking and game end conditions.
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
            Current score as an integer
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

    def is_win(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """
        Check if the player has won the game.
        
        A player wins when all bricks are destroyed.
        
        Args:
            bricks_destroyed: Number of bricks already destroyed
            total_bricks: Total number of bricks in the level
            
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return bricks_destroyed >= total_bricks

    def is_lose(self, bricks_remaining: int, lives: int) -> bool:
        """
        Check if the player has lost the game.
        
        A player loses when they run out of lives and bricks remain.
        
        Args:
            bricks_remaining: Number of bricks still remaining
            lives: Number of lives remaining
            
        Returns:
            True if player has no lives and bricks remain, False otherwise
        """
        return lives <= 0 and bricks_remaining > 0