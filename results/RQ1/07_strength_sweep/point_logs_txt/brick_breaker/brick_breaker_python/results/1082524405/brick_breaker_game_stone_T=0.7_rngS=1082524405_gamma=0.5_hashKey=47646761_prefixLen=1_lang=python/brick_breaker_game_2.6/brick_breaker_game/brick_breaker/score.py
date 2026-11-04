"""
Score implementation for the Brick Breaker game.

This module defines the Score class which handles the game's scoring system,
including updating scores and determining win/loss conditions.
"""

from typing import Optional


class Score:
    """
    Represents the score in the Brick Breaker game.
    
    The score tracks the player's points and determines game end conditions.
    """

    def __init__(self, initial_points: int = 0):
        """
        Initialize the Score with an optional initial value.
        
        Args:
            initial_points: Starting score value (default: 0)
        """
        self._points = initial_points

    @property
    def points(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: Current score value
        """
        return self._points

    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: Points to add to the current score
        """
        self._points += points

    def is_win(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """
        Check if the player has won the game.
        
        Args:
            bricks_destroyed: Number of bricks already destroyed
            total_bricks: Total number of bricks in the level
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return bricks_destroyed >= total_bricks

    def is_loss(self, lives: int) -> bool:
        """
        Check if the player has lost the game.
        
        Args:
            lives: Current number of lives remaining
            
        Returns:
            bool: True if no lives remain, False otherwise
        """
        return lives <= 0