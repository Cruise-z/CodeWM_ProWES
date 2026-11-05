"""
Score tracking and win/loss conditions for the brick breaker game.

This module defines the Score class which handles scoring logic,
win detection, and loss conditions for the game.
"""

from typing import Optional


class Score:
    """
    Represents the score tracking system in the brick breaker game.
    
    This class manages the player's score, tracks destroyed bricks,
    and determines win/loss conditions based on game progress.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize the score system with an optional starting score.
        
        Args:
            initial_score: The starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._max_bricks = 0

    @property
    def value(self) -> int:
        """
        Get the current score value.
        
        Returns:
            int: The current score
        """
        return self._score

    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed so far.
        
        Returns:
            int: Number of bricks destroyed
        """
        return self._bricks_destroyed

    def update(self, bricks_destroyed: int, max_bricks: int) -> None:
        """
        Update the score based on bricks destroyed and total bricks.
        
        Args:
            bricks_destroyed: Number of bricks destroyed in current frame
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
            bool: True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._max_bricks

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.
        
        Returns:
            bool: True if no bricks remain and ball is lost, False otherwise
        """
        # Loss condition: no bricks left and ball is below paddle
        # This would typically be determined by game state outside this class
        # For now, we'll assume this is handled by the game loop
        return False

    def reset(self) -> None:
        """
        Reset the score to initial values.
        """
        self._score = 0
        self._bricks_destroyed = 0
        self._max_bricks = 0