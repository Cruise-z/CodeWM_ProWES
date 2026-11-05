"""
Score tracking and game end conditions for the Brick Breaker game.

This module manages the player's score and determines win/loss conditions.
"""

from typing import Optional


class Score:
    """
    Tracks the player's score and game state.
    
    This class handles updating the score when bricks are destroyed
    and determining whether the player has won or lost the game.
    """

    def __init__(self) -> None:
        """Initialize the score tracker with zero points."""
        self._value = 0
        self._bricks_destroyed = 0
        self._max_bricks = 0

    @property
    def value(self) -> int:
        """
        Get the current score.
        
        Returns:
            The current score value
        """
        return self._value

    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.
        
        Returns:
            Number of bricks destroyed so far
        """
        return self._bricks_destroyed

    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the level.
        
        Args:
            count: Total number of bricks in the level
        """
        self._max_bricks = count

    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: Points to add to the current score
        """
        self._value += points
        self._bricks_destroyed += 1

    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            True if all bricks have been destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._max_bricks

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.
        
        This would typically be determined by other game conditions
        like lives or ball loss, but currently always returns False.
        
        Returns:
            False for now, as loss condition isn't implemented in this module
        """
        return False