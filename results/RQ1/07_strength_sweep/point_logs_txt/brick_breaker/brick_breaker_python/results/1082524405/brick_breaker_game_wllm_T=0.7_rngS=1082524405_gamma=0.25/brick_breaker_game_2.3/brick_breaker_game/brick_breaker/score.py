"""
Score tracking and game rules for the Brick Breaker game.

This module defines the Score class which handles score updates,
win/loss conditions, and game state management based on scoring.
"""

from typing import Optional


class Score:
    """Tracks the player's score and game state in the Brick Breaker game."""

    def __init__(self, initial_value: int = 0) -> None:
        """
        Initialize a new Score instance.

        Args:
            initial_value: The initial score value (default: 0)
        """
        self._value: int = initial_value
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

    def update(self, points: int) -> None:
        """
        Update the score by adding points.

        Args:
            points: Points to add to the current score
        """
        self._value += points

    def increment_bricks_destroyed(self) -> None:
        """
        Increment the count of destroyed bricks.
        
        This is used to determine win conditions.
        """
        self._bricks_destroyed += 1

    def set_max_bricks(self, count: int) -> None:
        """
        Set the maximum number of bricks in the game.
        
        This is used to determine win conditions.
        
        Args:
            count: Total number of bricks in the game
        """
        self._max_bricks = count

    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        Win condition: All bricks have been destroyed.
        
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        if self._max_bricks is None:
            return False
        return self._bricks_destroyed >= self._max_bricks

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.
        
        Loss condition: Ball has gone below the paddle (not implemented here).
        
        Returns:
            False as loss condition is not implemented in this module
        """
        # Loss condition would be implemented in game logic
        # This is a placeholder for future implementation
        return False