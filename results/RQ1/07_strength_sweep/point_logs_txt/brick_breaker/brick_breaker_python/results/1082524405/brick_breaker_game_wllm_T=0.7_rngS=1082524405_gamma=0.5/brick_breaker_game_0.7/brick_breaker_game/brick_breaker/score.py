"""
Score tracking and game rules for the Brick Breaker game.

This module handles the scoring system and determines win/loss conditions
based on the game state.
"""

from typing import Optional


class Score:
    """
    Represents the score in the Brick Breaker game.
    
    This class manages the current score and provides methods to update it
    and check game completion conditions.
    """

    def __init__(self, initial_value: int = 0):
        """
        Initialize the score tracker.
        
        Args:
            initial_value: Starting score value (default: 0)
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

    def is_win(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """
        Check if the player has won the game.
        
        Args:
            bricks_destroyed: Number of bricks destroyed so far
            total_bricks: Total number of bricks in the game
            
        Returns:
            True if all bricks have been destroyed, False otherwise
        """
        return bricks_destroyed >= total_bricks

    def is_loss(self, ball_y_position: float, screen_height: float) -> bool:
        """
        Check if the player has lost the game.
        
        Args:
            ball_y_position: Current Y position of the ball
            screen_height: Height of the game screen
            
        Returns:
            True if the ball has fallen below the screen, False otherwise
        """
        return ball_y_position > screen_height