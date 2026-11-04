"""
Score module for the Brick Breaker game.

This module defines the Score class which handles the player's score
tracking and game win/lose conditions.
"""

from typing import Optional


class Score:
    """
    Represents the score in the Brick Breaker game.
    
    The score tracks the player's points and determines game win/lose conditions.
    """
    
    def __init__(self, initial_points: int = 0):
        """
        Initialize a new Score instance.
        
        Args:
            initial_points: Initial score value (default: 0)
        """
        self._points: int = initial_points
        
    @property
    def points(self) -> int:
        """
        Get the current score.
        
        Returns:
            Current score value
        """
        return self._points
        
    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: Points to add to the current score
        """
        self._points += points
        
    def reset(self) -> None:
        """
        Reset the score to zero.
        """
        self._points = 0
        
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
        
    def is_lose(self, ball_lives: int) -> bool:
        """
        Check if the player has lost the game.
        
        Args:
            ball_lives: Number of lives remaining for the ball
            
        Returns:
            True if no lives remain, False otherwise
        """
        return ball_lives <= 0