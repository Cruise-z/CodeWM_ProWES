"""
Score tracking and game rules for the Brick Breaker game.

This module defines the Score class which handles the player's score
and implements win/loss conditions based on the game state.
"""

from typing import Optional


class Score:
    """
    Represents the score in the Brick Breaker game.
    
    The score tracks the player's points and determines game end conditions
    based on brick destruction and lives remaining.
    """

    def __init__(self, initial_value: int = 0) -> None:
        """
        Initialize a new Score instance.
        
        Args:
            initial_value: Initial score value (default: 0)
        """
        self._value: int = initial_value
        self._max_value: Optional[int] = None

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
            points: Points to add to the current score
        """
        self._value += points

    def reset(self) -> None:
        """
        Reset the score to zero.
        """
        self._value = 0

    def set_max(self, max_value: int) -> None:
        """
        Set the maximum possible score.
        
        Args:
            max_value: Maximum score value
        """
        self._max_value = max_value

    def is_win(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """
        Check if the player has won the game.
        
        Args:
            bricks_destroyed: Number of bricks destroyed so far
            total_bricks: Total number of bricks in the game
            
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return bricks_destroyed >= total_bricks

    def is_lose(self, lives: int) -> bool:
        """
        Check if the player has lost the game.
        
        Args:
            lives: Number of lives remaining
            
        Returns:
            True if no lives remain, False otherwise
        """
        return lives <= 0