"""
Score tracking and game end conditions for the Brick Breaker game.

This module defines the Score class which manages the player's score
and determines game win/lose conditions.
"""

from typing import Optional


class Score:
    """
    Manages the player's score and game state in the Brick Breaker game.
    
    The score tracks points earned by destroying bricks and determines
    when the player has won or lost the game.
    """

    def __init__(self, initial_value: int = 0) -> None:
        """
        Initialize a new Score instance.
        
        Args:
            initial_value: Starting score value (default: 0)
        """
        self._value: int = initial_value

    @property
    def value(self) -> int:
        """
        Get the current score value.
        
        Returns:
            Current score as an integer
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
        
        A player wins when all bricks have been destroyed.
        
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
        
        A player loses when they run out of ball lives.
        
        Args:
            ball_lives: Number of remaining ball lives
            
        Returns:
            True if no lives remain, False otherwise
        """
        return ball_lives <= 0