"""
Score tracking and win/loss rules for the brick breaker game.

This module defines the Score class which handles the player's score
and determines game end conditions.
"""

from typing import Optional


class Score:
    """
    Represents the score in the brick breaker game.
    
    Tracks the player's score and determines when the game is won or lost.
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
            bool: True if all bricks are destroyed, False otherwise
        """
        return bricks_destroyed >= total_bricks
    
    def is_loss(self, ball_y_position: float, screen_height: float) -> bool:
        """
        Check if the player has lost the game.
        
        Args:
            ball_y_position (float): Current y-coordinate of the ball
            screen_height (float): Height of the game screen
            
        Returns:
            bool: True if the ball has passed the bottom of the screen, False otherwise
        """
        return ball_y_position >= screen_height