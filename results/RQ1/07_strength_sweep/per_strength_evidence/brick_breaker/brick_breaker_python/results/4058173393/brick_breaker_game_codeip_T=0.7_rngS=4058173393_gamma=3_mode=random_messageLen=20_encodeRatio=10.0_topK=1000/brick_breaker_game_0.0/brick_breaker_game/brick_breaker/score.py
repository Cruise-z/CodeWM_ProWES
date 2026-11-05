"""
Score tracking and win/loss conditions for the brick breaker game.

This module defines the Score class which manages the player's score
and determines game win/loss conditions.
"""

from typing import Optional


class Score:
    """
    Manages the score and game state for the brick breaker game.
    
    Tracks the player's score and determines when the game is won or lost.
    """
    
    def __init__(self, initial_value: int = 0) -> None:
        """
        Initialize the score with an optional initial value.
        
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
        
        A player wins when all bricks have been destroyed.
        
        Args:
            bricks_destroyed: Number of bricks that have been destroyed
            total_bricks: Total number of bricks in the game
            
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return bricks_destroyed >= total_bricks
        
    def is_loss(self, balls_lost: int, max_balls: int) -> bool:
        """
        Check if the player has lost the game.
        
        A player loses when they have lost all their balls.
        
        Args:
            balls_lost: Number of balls that have been lost
            max_balls: Maximum number of balls allowed in the game
            
        Returns:
            True if all balls are lost, False otherwise
        """
        return balls_lost >= max_balls