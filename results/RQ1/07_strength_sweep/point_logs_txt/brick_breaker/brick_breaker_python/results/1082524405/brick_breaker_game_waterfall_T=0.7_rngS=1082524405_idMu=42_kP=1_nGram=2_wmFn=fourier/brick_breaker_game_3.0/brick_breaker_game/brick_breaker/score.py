"""
Score tracking and win/loss rules for the brick breaker game.

This module defines the Score class which manages the player's score
and determines game end conditions.
"""

from typing import Optional


class Score:
    """
    Represents the score in the brick breaker game.
    
    The score tracks points earned by destroying bricks and determines
    when the player wins or loses the game.
    """
    
    def __init__(self, initial_value: int = 0):
        """
        Initialize the score with an optional initial value.
        
        Args:
            initial_value (int): Starting score value (default: 0)
        """
        self._value = initial_value
    
    @property
    def value(self) -> int:
        """
        Get the current score value.
        
        Returns:
            int: Current score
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
    
    def is_loss(self, bricks_remaining: int, lives: int) -> bool:
        """
        Check if the player has lost the game.
        
        Args:
            bricks_remaining (int): Number of bricks remaining to be destroyed
            lives (int): Number of lives the player has left
            
        Returns:
            bool: True if player has no lives left, False otherwise
        """
        return lives <= 0