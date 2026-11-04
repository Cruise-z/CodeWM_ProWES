"""
Score tracking and game end conditions for the Brick Breaker game.

This module manages the player's score and determines game win/lose conditions.
"""

from typing import Optional


class Score:
    """
    Tracks the player's score and game state in the Brick Breaker game.
    
    This class handles scoring points for destroying bricks and determines
    when the player has won or lost the game.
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
        Update the score by adding the specified points.
        
        Args:
            points: Points to add to the score (default: 10)
        """
        self._score += points
        self._bricks_destroyed += 1

    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the level.
        
        Args:
            count: Total number of bricks in the level
        """
        self._max_bricks = count

    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            bool: True if all bricks have been destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._max_bricks

    def is_lose(self) -> bool:
        """
        Check if the player has lost the game.
        
        This would typically be determined by other game mechanics like
        lives or ball loss, but this implementation only checks if
        bricks are remaining.
        
        Returns:
            bool: True if no bricks remain (but this is a simplified check)
        """
        # In a more complex game, this might check lives or other conditions
        # For now, we'll consider losing when no bricks are left to destroy
        # This is a placeholder for potential future expansion
        return self._bricks_destroyed < self._max_bricks and self._max_bricks > 0

    def reset(self) -> None:
        """
        Reset the score and brick counts to initial values.
        """
        self._score = 0
        self._bricks_destroyed = 0
        self._max_bricks = 0