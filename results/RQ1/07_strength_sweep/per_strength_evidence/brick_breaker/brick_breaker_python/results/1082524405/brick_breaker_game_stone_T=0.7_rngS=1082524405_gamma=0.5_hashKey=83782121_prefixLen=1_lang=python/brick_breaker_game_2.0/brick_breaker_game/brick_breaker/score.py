"""
Score tracking and game end conditions for the Brick Breaker game.

This module defines the Score class which manages the player's score
and determines win/loss conditions.
"""

from typing import Optional


class Score:
    """
    Manages the score and game end conditions in the Brick Breaker game.
    
    The score increases when bricks are destroyed and decreases when
    the ball is missed. The game ends when all bricks are destroyed
    (win) or when the ball is missed (loss).
    """

    def __init__(self, initial_value: int = 0):
        """
        Initialize a new Score instance.
        
        Args:
            initial_value: The starting score value (default: 0)
        """
        self._value = initial_value

    @property
    def value(self) -> int:
        """
        Get the current score value.
        
        Returns:
            int: The current score
        """
        return self._value

    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: The number of points to add (can be negative)
        """
        self._value += points

    def is_win(self, total_bricks: int, destroyed_bricks: int) -> bool:
        """
        Check if the player has won the game.
        
        The player wins when all bricks have been destroyed.
        
        Args:
            total_bricks: Total number of bricks in the game
            destroyed_bricks: Number of bricks that have been destroyed
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return destroyed_bricks >= total_bricks

    def is_loss(self, ball_missed: bool) -> bool:
        """
        Check if the player has lost the game.
        
        The player loses when the ball is missed (goes below the paddle).
        
        Args:
            ball_missed: Whether the ball has been missed
            
        Returns:
            bool: True if the ball was missed, False otherwise
        """
        return ball_missed