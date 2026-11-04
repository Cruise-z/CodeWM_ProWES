"""
Score tracking and game end conditions for the Brick Breaker game.

This module defines the Score class which handles scoring logic,
win/loss conditions, and game state management based on score.
"""

from typing import Optional


class Score:
    """
    Represents the score in the Brick Breaker game.
    
    The score tracks points earned by destroying bricks and determines
    game win/lose conditions.
    """

    def __init__(self, initial_value: int = 0) -> None:
        """
        Initialize a new Score instance.
        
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
        
    def is_win(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """
        Check if the player has won the game.
        
        A player wins when all bricks are destroyed.
        
        Args:
            bricks_destroyed: Number of bricks already destroyed
            total_bricks: Total number of bricks in the game
            
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return bricks_destroyed >= total_bricks
        
    def is_loss(self, ball_lives: int) -> bool:
        """
        Check if the player has lost the game.
        
        A player loses when they run out of lives.
        
        Args:
            ball_lives: Number of remaining ball lives
            
        Returns:
            True if no lives remain, False otherwise
        """
        return ball_lives <= 0