"""
Score tracking and win/loss conditions for the brick breaker game.

This module provides the Score class which manages the player's score
and determines game win/loss states based on brick destruction.
"""

from typing import Optional


class Score:
    """
    Tracks the player's score and game state in the brick breaker game.
    
    The score increases when bricks are destroyed and determines whether
    the player has won the game.
    """
    
    def __init__(self, initial_value: int = 0):
        """
        Initialize the score tracker.
        
        Args:
            initial_value (int): Starting score value (default: 0)
        """
        self._value = initial_value
        self._max_value = initial_value
    
    @property
    def value(self) -> int:
        """
        Get the current score value.
        
        Returns:
            int: Current score
        """
        return self._value
    
    @property
    def max_value(self) -> int:
        """
        Get the maximum possible score.
        
        Returns:
            int: Maximum possible score
        """
        return self._max_value
    
    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points (int): Points to add to the current score
        """
        self._value += points
        self._max_value = max(self._max_value, self._value)
    
    def is_win(self, total_bricks: int, destroyed_bricks: int) -> bool:
        """
        Check if the player has won the game.
        
        Args:
            total_bricks (int): Total number of bricks in the game
            destroyed_bricks (int): Number of bricks already destroyed
            
        Returns:
            bool: True if all bricks have been destroyed, False otherwise
        """
        return destroyed_bricks >= total_bricks
    
    def is_loss(self, ball_lives: int) -> bool:
        """
        Check if the player has lost the game.
        
        Args:
            ball_lives (int): Number of remaining lives for the ball
            
        Returns:
            bool: True if no lives remain, False otherwise
        """
        return ball_lives <= 0