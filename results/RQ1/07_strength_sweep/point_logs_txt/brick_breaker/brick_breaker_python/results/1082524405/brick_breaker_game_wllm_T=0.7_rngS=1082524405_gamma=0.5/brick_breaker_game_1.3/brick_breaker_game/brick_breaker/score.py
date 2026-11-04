"""
Score tracking and game end conditions for the Brick Breaker game.

This module defines the Score class which handles scoring logic
and determines win/loss conditions based on game progress.
"""

from typing import Optional


class Score:
    """
    Represents the score in the Brick Breaker game.
    
    Tracks the player's score and determines game end conditions.
    """

    def __init__(self) -> None:
        """
        Initialize a new Score instance.
        """
        self._value: int = 0
        self._max_bricks: Optional[int] = None
        self._bricks_destroyed: int = 0

    @property
    def value(self) -> int:
        """
        Get the current score value.
        
        Returns:
            The current score
        """
        return self._value

    @property
    def max_bricks(self) -> Optional[int]:
        """
        Get the maximum number of bricks in the game.
        
        Returns:
            The total number of bricks, or None if not set
        """
        return self._max_bricks

    @max_bricks.setter
    def max_bricks(self, value: int) -> None:
        """
        Set the maximum number of bricks in the game.
        
        Args:
            value: Total number of bricks in the game
        """
        self._max_bricks = value

    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed so far.
        
        Returns:
            Number of bricks destroyed
        """
        return self._bricks_destroyed

    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: Points to add to the current score
        """
        self._value += points

    def brick_destroyed(self, points: int = 10) -> None:
        """
        Record that a brick was destroyed and update score.
        
        Args:
            points: Points awarded for destroying a brick (default: 10)
        """
        if self._max_bricks is not None:
            self._bricks_destroyed += 1
        self.update(points)

    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            True if all bricks have been destroyed, False otherwise
        """
        if self._max_bricks is None:
            return False
        return self._bricks_destroyed >= self._max_bricks

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.
        
        Note: In this simplified implementation, loss condition is not defined.
        This method could be extended to check for lives or other conditions.
        
        Returns:
            Always returns False in this implementation
        """
        return False