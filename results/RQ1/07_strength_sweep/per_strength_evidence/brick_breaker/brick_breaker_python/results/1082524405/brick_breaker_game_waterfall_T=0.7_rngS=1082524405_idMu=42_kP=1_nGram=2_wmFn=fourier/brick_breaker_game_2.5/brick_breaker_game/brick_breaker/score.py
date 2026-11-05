"""
Score tracking and win/loss conditions for the brick breaker game.

This module manages the player's score and determines game end conditions
such as winning or losing.
"""

from typing import List


class Score:
    """
    Tracks the player's score and game end conditions.
    
    This class manages the current score, updates it based on brick destruction,
    and determines whether the player has won or lost the game.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize the score tracker.
        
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
            The current score value
        """
        return self._score

    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.
        
        Returns:
            Number of bricks that have been destroyed
        """
        return self._bricks_destroyed

    @property
    def max_bricks(self) -> int:
        """
        Get the total number of bricks in the game.
        
        Returns:
            Total number of bricks
        """
        return self._max_bricks

    def set_max_bricks(self, count: int) -> None:
        """
        Set the maximum number of bricks in the game.
        
        Args:
            count: Total number of bricks in the level
        """
        self._max_bricks = count

    def update(self, bricks: List) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks: List of all bricks in the game
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        
        # Update score if bricks were destroyed
        if destroyed_count > self._bricks_destroyed:
            # Each brick gives 10 points
            self._score += (destroyed_count - self._bricks_destroyed) * 10
            self._bricks_destroyed = destroyed_count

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
        
        Returns:
            True if the ball has fallen below the paddle, False otherwise
        """
        # Loss condition is handled elsewhere in the game loop
        # This method exists for consistency with the interface
        return False