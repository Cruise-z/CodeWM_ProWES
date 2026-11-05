"""
Score tracking and game end conditions for the Brick Breaker game.

This module defines the Score class which handles scoring logic,
win/loss conditions, and score updates during gameplay.
"""

from typing import Optional


class Score:
    """
    Represents the score tracking system in the Brick Breaker game.
    
    This class manages the player's score, tracks game progress,
    and determines win/loss conditions.
    """

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize the score tracker with an optional initial score.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._max_bricks = 0

    @property
    def value(self) -> int:
        """
        Get the current score value.
        
        Returns:
            Current score as an integer
        """
        return self._score

    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed so far.
        
        Returns:
            Number of destroyed bricks as an integer
        """
        return self._bricks_destroyed

    def update(self, bricks_destroyed: int, max_bricks: int) -> None:
        """
        Update the score based on bricks destroyed and game progress.
        
        Args:
            bricks_destroyed: Number of bricks destroyed in the current frame
            max_bricks: Total number of bricks in the level
        """
        self._bricks_destroyed = bricks_destroyed
        self._max_bricks = max_bricks
        # Simple scoring: 10 points per brick destroyed
        self._score = self._bricks_destroyed * 10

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
        
        Note: In this simplified version, loss occurs when the ball goes below the screen.
        This would typically be handled at the game level.
        
        Returns:
            False in this implementation (loss condition handled externally)
        """
        # Loss condition would be handled at the game level
        # This is a placeholder for potential future implementation
        return False