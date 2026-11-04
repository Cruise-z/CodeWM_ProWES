"""
Score tracking and win/loss conditions for the brick breaker game.

This module defines the Score class which manages the player's score,
determines win/loss conditions, and provides methods for updating scores.
"""

from typing import List


class Score:
    """
    Represents the score tracking system for the brick breaker game.
    
    This class manages the current score, tracks destroyed bricks,
    and determines when the player has won or lost the game.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize the score tracking system.
        
        Args:
            initial_score (int): Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._total_bricks = 0

    @property
    def value(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score value
        """
        return self._score

    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.
        
        Returns:
            int: Number of bricks destroyed so far
        """
        return self._bricks_destroyed

    @property
    def total_bricks(self) -> int:
        """
        Get the total number of bricks in the game.
        
        Returns:
            int: Total number of bricks
        """
        return self._total_bricks

    def update(self, bricks: List['Brick']) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks (List[Brick]): List of all bricks in the game
        """
        # Count destroyed bricks and update score
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        
        # Only update if there's a change
        if destroyed_count != self._bricks_destroyed:
            self._bricks_destroyed = destroyed_count
            self._score = self._bricks_destroyed * 10  # 10 points per brick

    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the game.
        
        Args:
            count (int): Total number of bricks
        """
        self._total_bricks = count

    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._total_bricks

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.
        
        Note: In this basic implementation, loss condition is not defined
        since the game doesn't track lives or ball loss. This method returns False.
        
        Returns:
            bool: Always False in this implementation
        """
        return False