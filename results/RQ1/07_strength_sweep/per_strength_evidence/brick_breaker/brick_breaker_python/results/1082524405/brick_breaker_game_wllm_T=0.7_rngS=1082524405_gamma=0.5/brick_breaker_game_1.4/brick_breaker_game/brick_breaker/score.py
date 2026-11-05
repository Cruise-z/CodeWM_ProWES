"""
Score tracking and game end conditions for the Brick Breaker game.

This module defines the Score class which handles scoring logic
and determines when the player wins or loses.
"""

from typing import Optional


class Score:
    """
    Represents the score in the Brick Breaker game.
    
    This class tracks the player's score and determines game end conditions
    based on the number of bricks destroyed.
    """

    def __init__(self) -> None:
        """Initialize a new Score instance."""
        self._value: int = 0
        self._bricks_destroyed: int = 0
        self._total_bricks: int = 0

    @property
    def value(self) -> int:
        """
        Get the current score value.
        
        Returns:
            The current score
        """
        return self._value

    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.
        
        Returns:
            The number of bricks destroyed
        """
        return self._bricks_destroyed

    def update(self, points: int) -> None:
        """
        Update the score by adding the specified points.
        
        Args:
            points: The number of points to add to the score
        """
        self._value += points

    def increment_bricks_destroyed(self) -> None:
        """
        Increment the count of destroyed bricks.
        
        This method should be called whenever a brick is successfully destroyed.
        """
        self._bricks_destroyed += 1

    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the game.
        
        Args:
            count: The total number of bricks in the level
        """
        self._total_bricks = count

    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            True if all bricks have been destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._total_bricks

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.
        
        Note: This implementation assumes the game ends when the ball 
        goes past the paddle. This would typically be checked in the game loop.
        
        Returns:
            False for this basic implementation, as loss condition 
            depends on ball position in the main game loop
        """
        # Basic implementation - in a full game this would check if ball
        # has gone past the paddle
        return False