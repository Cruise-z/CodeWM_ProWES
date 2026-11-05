"""
Score tracking and game rules for the Brick Breaker game.

This module defines the Score class which handles score updates
and win/loss conditions.
"""

from typing import Optional


class Score:
    """
    Represents the score in the Brick Breaker game.
    
    Keeps track of the player's score and determines game win/loss conditions.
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
            points: Number of points to add to the score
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
            bricks_destroyed: Number of bricks destroyed
            total_bricks: Total number of bricks in the game
            
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return bricks_destroyed >= total_bricks

    def is_loss(self, ball_y_position: float, screen_height: float) -> bool:
        """
        Check if the player has lost the game.
        
        Args:
            ball_y_position: Current y-position of the ball
            screen_height: Height of the game screen
            
        Returns:
            True if the ball has fallen below the screen, False otherwise
        """
        return ball_y_position > screen_height