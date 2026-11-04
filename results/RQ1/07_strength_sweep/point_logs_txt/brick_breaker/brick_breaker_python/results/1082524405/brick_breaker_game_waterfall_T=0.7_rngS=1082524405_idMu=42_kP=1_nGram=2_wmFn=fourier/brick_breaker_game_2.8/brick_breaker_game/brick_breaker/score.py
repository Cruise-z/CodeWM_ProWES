"""
Score tracking and win/loss conditions for the brick breaker game.

This module defines the Score class which manages the player's score
and determines game end conditions.
"""

from typing import Optional


class Score:
    """
    Represents the score in the brick breaker game.
    
    Tracks the player's score and provides methods to update it.
    Also handles win/loss conditions based on game progress.
    """
    
    def __init__(self, initial_value: int = 0):
        """
        Initialize the score with an optional initial value.
        
        Args:
            initial_value (int): Starting score value, defaults to 0
        """
        self._value = initial_value
    
    @property
    def value(self) -> int:
        """
        Get the current score value.
        
        Returns:
            int: The current score
        """
        return self._value
    
    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points (int): Points to add to the current score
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
        
        Args:
            bricks_destroyed (int): Number of bricks already destroyed
            total_bricks (int): Total number of bricks in the game
            
        Returns:
            bool: True if all bricks have been destroyed, False otherwise
        """
        return bricks_destroyed >= total_bricks
    
    def is_loss(self, balls_left: int) -> bool:
        """
        Check if the player has lost the game.
        
        Args:
            balls_left (int): Number of balls remaining
            
        Returns:
            bool: True if no balls are left, False otherwise
        """
        return balls_left <= 0