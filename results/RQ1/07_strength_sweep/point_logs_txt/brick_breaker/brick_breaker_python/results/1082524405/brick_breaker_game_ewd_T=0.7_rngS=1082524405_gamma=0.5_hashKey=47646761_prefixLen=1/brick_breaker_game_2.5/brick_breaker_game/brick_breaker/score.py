"""
Score tracking and game rules for the Brick Breaker game.

This module manages the player's score and determines game win/loss conditions.
"""

from typing import Optional


class Score:
    """
    Tracks the player's score and game state in the Brick Breaker game.
    
    This class handles updating the score when bricks are destroyed and
    determining whether the player has won or lost the game.
    """

    def __init__(self, initial_value: int = 0) -> None:
        """
        Initialize a new Score instance.
        
        Args:
            initial_value: The initial score value (default: 0)
        """
        self._value: int = initial_value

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
            points: The number of points to add to the score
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

    def is_loss(self, bricks_remaining: int, lives: int) -> bool:
        """
        Check if the player has lost the game.
        
        A player loses when they run out of lives (typically when the ball
        falls below the paddle).
        
        Args:
            bricks_remaining: Number of bricks remaining
            lives: Number of lives remaining
            
        Returns:
            True if player has no lives left, False otherwise
        """
        return lives <= 0

    def reset(self) -> None:
        """
        Reset the score to zero.
        """
        self._value = 0