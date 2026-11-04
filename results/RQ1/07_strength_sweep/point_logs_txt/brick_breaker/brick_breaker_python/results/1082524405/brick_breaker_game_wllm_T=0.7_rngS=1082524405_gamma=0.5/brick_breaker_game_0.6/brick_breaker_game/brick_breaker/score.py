"""
Score management for the Brick Breaker game.

This module defines the Score class which handles tracking the player's score
and determining win/loss conditions.
"""

from typing import List


class Score:
    """
    Represents the score in the Brick Breaker game.
    
    Tracks the player's score and determines if the player has won or lost.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._total_bricks = 0

    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: Number of points to add to the score
        """
        self._score += points
        self._bricks_destroyed += 1

    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score
        """
        return self._score

    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the game.
        
        Args:
            count: Total number of bricks
        """
        self._total_bricks = count

    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            bool: True if all bricks have been destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._total_bricks

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.
        
        Returns:
            bool: Always returns False for this implementation,
                  as loss condition is not defined in the design
        """
        # Loss condition not specified in the design, so always return False
        return False