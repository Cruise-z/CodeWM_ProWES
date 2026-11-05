"""
Score tracking and win/loss rules for the brick breaker game.

This module defines the Score class which handles the player's score
and determines game end conditions.
"""

from typing import Optional


class Score:
    """
    Represents the score in the brick breaker game.
    
    The score tracks points earned by destroying bricks and determines
    win/loss conditions based on remaining bricks.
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
            int: Current score value
        """
        return self._value
    
    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points (int): Points to add to the current score
        """
        self._value += points
    
    def is_win(self, bricks: list) -> bool:
        """
        Check if the player has won the game.
        
        A player wins when all bricks have been destroyed.
        
        Args:
            bricks (list): List of bricks in the game
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return all(brick.destroyed for brick in bricks)
    
    def is_loss(self, ball_y: float, screen_height: float) -> bool:
        """
        Check if the player has lost the game.
        
        A player loses when the ball falls below the screen.
        
        Args:
            ball_y (float): Current y-coordinate of the ball
            screen_height (float): Height of the game screen
            
        Returns:
            bool: True if ball has fallen below screen, False otherwise
        """
        return ball_y > screen_height