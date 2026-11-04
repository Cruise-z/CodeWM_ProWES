"""
Score tracking and win/loss rules for the Brick Breaker game.

This module defines the Score class which handles the player's score
and determines game win/loss conditions.
"""

from typing import Optional


class Score:
    """
    Tracks the player's score and game state in the Brick Breaker game.
    
    The score increases when bricks are destroyed and determines whether
    the player has won the game.
    """

    def __init__(self) -> None:
        """Initialize a new Score instance with zero points."""
        self._value: int = 0

    @property
    def value(self) -> int:
        """
        Get the current score value.
        
        Returns:
            The current score as an integer
        """
        return self._value

    def update(self, points: int) -> None:
        """
        Update the score by adding the specified points.
        
        Args:
            points: The number of points to add to the score
        """
        self._value += points

    def reset(self) -> None:
        """Reset the score to zero."""
        self._value = 0

    def is_win(self, total_bricks: int, destroyed_bricks: int) -> bool:
        """
        Check if the player has won the game.
        
        A player wins when all bricks have been destroyed.
        
        Args:
            total_bricks: Total number of bricks in the game
            destroyed_bricks: Number of bricks that have been destroyed
            
        Returns:
            True if all bricks have been destroyed, False otherwise
        """
        return destroyed_bricks >= total_bricks

    def is_loss(self, lives: int) -> bool:
        """
        Check if the player has lost the game.
        
        A player loses when they run out of lives.
        
        Args:
            lives: Current number of lives remaining
            
        Returns:
            True if no lives remain, False otherwise
        """
        return lives <= 0