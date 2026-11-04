"""
Score tracking and game end conditions for the Brick Breaker game.

This module defines the Score class which handles scoring logic
and determines win/lose conditions based on brick destruction.
"""

from typing import Optional


class Score:
    """
    Represents the score in the Brick Breaker game.
    
    Tracks the player's score and determines game end conditions
    based on brick destruction.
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

    def is_win(self, total_bricks: int, destroyed_bricks: int) -> bool:
        """
        Check if the player has won the game.
        
        A player wins when all bricks have been destroyed.
        
        Args:
            total_bricks (int): Total number of bricks in the game.
            destroyed_bricks (int): Number of bricks that have been destroyed.
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise.
        """
        return destroyed_bricks >= total_bricks

    def is_lose(self, ball_lost: bool) -> bool:
        """
        Check if the player has lost the game.
        
        A player loses when the ball goes below the paddle.
        
        Args:
            ball_lost (bool): True if the ball has gone below the paddle, False otherwise.
            
        Returns:
            bool: True if the ball was lost, False otherwise.
        """
        return ball_lost