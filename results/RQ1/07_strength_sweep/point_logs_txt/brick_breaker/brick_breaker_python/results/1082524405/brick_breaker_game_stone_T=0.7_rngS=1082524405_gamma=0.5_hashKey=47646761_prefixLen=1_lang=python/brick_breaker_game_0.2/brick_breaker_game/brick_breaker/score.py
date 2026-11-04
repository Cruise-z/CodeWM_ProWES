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

    def update(self, points: int) -> None:
        """
        Add points to the current score.
        
        Args:
            points: Number of points to add to the score
        """
        self._current_score += points

    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score
        """
        return self._current_score

    def is_win(self, total_bricks: int, destroyed_bricks: int) -> bool:
        """
        Check if the player has won the game.
        
        A player wins when all bricks have been destroyed.
        
        Args:
            total_bricks: Total number of bricks in the game
            destroyed_bricks: Number of bricks that have been destroyed
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return destroyed_bricks >= total_bricks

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