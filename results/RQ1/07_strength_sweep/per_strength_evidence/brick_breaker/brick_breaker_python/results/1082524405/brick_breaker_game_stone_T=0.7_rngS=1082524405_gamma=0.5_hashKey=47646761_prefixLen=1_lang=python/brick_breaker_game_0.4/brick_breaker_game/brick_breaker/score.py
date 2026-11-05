"""
Score management for the Brick Breaker game.

This module defines the Score class which handles tracking and updating
the player's score throughout the game.
"""

from typing import Optional


class Score:
    """
    Represents the score in the Brick Breaker game.
    
    The score tracks points earned by destroying bricks and can determine
    if the player has won the game.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._current_score = initial_score
        self._max_score = 0

    @property
    def current_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score
        """
        return self._current_score

    @property
    def max_score(self) -> int:
        """
        Get the maximum possible score.
        
        Returns:
            int: The maximum possible score
        """
        return self._max_score

    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: Points to add to the current score
        """
        self._current_score += points
        self._max_score = max(self._max_score, self._current_score)

    def reset(self) -> None:
        """
        Reset the score to zero.
        """
        self._current_score = 0

    def is_win(self, total_bricks: int, bricks_destroyed: int) -> bool:
        """
        Check if the player has won the game.
        
        A player wins when all bricks have been destroyed.
        
        Args:
            total_bricks: Total number of bricks in the game
            bricks_destroyed: Number of bricks that have been destroyed
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return bricks_destroyed >= total_bricks

    def is_loss(self, lives: int) -> bool:
        """
        Check if the player has lost the game.
        
        A player loses when they run out of lives.
        
        Args:
            lives: Number of remaining lives
            
        Returns:
            bool: True if no lives remain, False otherwise
        """
        return lives <= 0