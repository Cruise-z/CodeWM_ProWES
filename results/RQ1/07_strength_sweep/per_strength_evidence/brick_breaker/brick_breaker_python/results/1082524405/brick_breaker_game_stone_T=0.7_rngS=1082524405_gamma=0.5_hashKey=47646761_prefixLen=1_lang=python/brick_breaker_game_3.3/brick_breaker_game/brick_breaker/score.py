"""
Score implementation for the Brick Breaker game.

This module defines the Score class which handles the player's score
tracking and win/loss condition checking.
"""

from typing import Union


class Score:
    """
    Represents the score in the Brick Breaker game.
    
    The score tracks the player's points and determines game win/loss conditions.
    """

    def __init__(self, initial_value: int = 0):
        """
        Initialize the Score with an initial value.
        
        Args:
            initial_value (int): Starting score value (default: 0).
        """
        self._value = initial_value

    @property
    def value(self) -> int:
        """
        Get the current score value.
        
        Returns:
            int: The current score.
        """
        return self._value

    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points (int): Points to add to the current score.
        """
        self._value += points

    def is_win(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """
        Check if the player has won the game.
        
        A player wins when all bricks are destroyed.
        
        Args:
            bricks_destroyed (int): Number of bricks already destroyed.
            total_bricks (int): Total number of bricks in the game.
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise.
        """
        return bricks_destroyed >= total_bricks

    def is_loss(self, ball_y_position: float, screen_height: int) -> bool:
        """
        Check if the player has lost the game.
        
        A player loses when the ball falls below the screen.
        
        Args:
            ball_y_position (float): Current y-position of the ball.
            screen_height (int): Height of the game screen.
            
        Returns:
            bool: True if the ball has fallen below the screen, False otherwise.
        """
        return ball_y_position > screen_height