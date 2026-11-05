"""
Score module for the Brick Breaker game.

This module defines the Score class which handles the game's scoring system
and win/loss conditions.
"""

from typing import Optional


class Score:
    """
    Represents the score in the Brick Breaker game.
    
    The score tracks points earned by destroying bricks and determines
    win/loss conditions based on remaining bricks.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score (int): The starting score value.
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._total_bricks = 0

    def add_points(self, points: int) -> None:
        """
        Add points to the current score.
        
        Args:
            points (int): The number of points to add.
        """
        self._score += points

    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score.
        """
        return self._score

    def increment_bricks_destroyed(self) -> None:
        """
        Increment the count of destroyed bricks.
        """
        self._bricks_destroyed += 1

    def set_total_bricks(self, total: int) -> None:
        """
        Set the total number of bricks in the game.
        
        Args:
            total (int): The total number of bricks.
        """
        self._total_bricks = total

    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            bool: True if all bricks have been destroyed, False otherwise.
        """
        return self._bricks_destroyed >= self._total_bricks

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.
        
        Note: This implementation assumes loss condition is handled elsewhere
        (e.g., ball falling below paddle).
        
        Returns:
            bool: Always returns False in this basic implementation.
        """
        return False

    def reset(self) -> None:
        """
        Reset the score to initial values.
        """
        self._score = 0
        self._bricks_destroyed = 0
        self._total_bricks = 0