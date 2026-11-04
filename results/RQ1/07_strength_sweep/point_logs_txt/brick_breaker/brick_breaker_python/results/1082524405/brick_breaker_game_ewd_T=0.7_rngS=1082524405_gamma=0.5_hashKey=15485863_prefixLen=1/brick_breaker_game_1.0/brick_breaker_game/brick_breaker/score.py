"""
Score tracking and game end conditions for the Brick Breaker game.

This module provides the Score class which manages the player's score
and determines game win/loss conditions.
"""

from typing import List


class Score:
    """
    Manages the player's score and game end conditions.
    
    Tracks points earned from destroying bricks and determines when
    the game should end based on win/loss criteria.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score (int): The starting score (default: 0).
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._total_bricks = 0

    def update(self, points: int) -> None:
        """
        Add points to the current score.
        
        Args:
            points (int): The number of points to add.
        """
        self._score += points
        self._bricks_destroyed += 1

    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score.
        """
        return self._score

    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the game.
        
        Args:
            count (int): The total number of bricks.
        """
        self._total_bricks = count

    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            bool: True if all bricks have been destroyed, False otherwise.
        """
        return self._bricks_destroyed >= self._total_bricks

    def is_loss(self, lives: int) -> bool:
        """
        Check if the player has lost the game.
        
        Args:
            lives (int): The number of remaining lives.
            
        Returns:
            bool: True if the player has no lives left, False otherwise.
        """
        return lives <= 0