"""
Score tracking and game end conditions for the Brick Breaker game.

This module defines the Score class which manages the player's score
and determines win/loss conditions.
"""

from typing import Optional


class Score:
    """
    Manages the score and game end conditions in the Brick Breaker game.
    
    Tracks points earned by destroying bricks and determines when the game
    has been won or lost.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._max_bricks = 0

    @property
    def value(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score
        """
        return self._score

    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.
        
        Returns:
            int: Number of bricks destroyed
        """
        return self._bricks_destroyed

    def update(self, points: int = 10) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: Points to add to the score (default: 10)
        """
        self._score += points
        self._bricks_destroyed += 1

    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the level.
        
        Args:
            count: Total number of bricks
        """
        self._max_bricks = count

    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._max_bricks

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.
        
        Returns:
            bool: Always returns False for this implementation
        """
        # In this basic implementation, there's no loss condition
        # (e.g., ball falling below paddle)
        return False