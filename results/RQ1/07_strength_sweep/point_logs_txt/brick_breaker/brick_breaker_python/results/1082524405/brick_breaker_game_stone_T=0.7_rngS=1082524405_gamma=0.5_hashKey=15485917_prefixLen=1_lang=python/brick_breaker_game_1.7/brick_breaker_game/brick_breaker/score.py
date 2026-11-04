"""
Score tracking and win/loss conditions for the brick breaker game.

This module defines the Score class responsible for managing the player's score
and determining game end conditions.
"""

from typing import List
from .brick import Brick


class Score:
    """
    Tracks the player's score and manages game end conditions.
    
    The score increases when bricks are destroyed and determines
    whether the player has won the game.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize the score tracker.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0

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

    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks: List of all bricks in the game
        """
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        if destroyed_count > self._bricks_destroyed:
            # Award points for newly destroyed bricks
            new_destroyed = destroyed_count - self._bricks_destroyed
            self._score += new_destroyed * 10
            self._bricks_destroyed = destroyed_count

    def check_win_condition(self, total_bricks: int) -> bool:
        """
        Check if all bricks have been destroyed.
        
        Args:
            total_bricks: Total number of bricks in the game
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= total_bricks

    def reset(self) -> None:
        """
        Reset the score and brick count.
        """
        self._score = 0
        self._bricks_destroyed = 0