"""
Score tracking and game state management for the Brick Breaker game.

This module handles the scoring system, win/lose conditions,
and overall game state management.
"""

from typing import Optional


class Score:
    """
    Manages the player's score and game state in the Brick Breaker game.
    
    The Score class tracks points earned by destroying bricks,
    determines win/lose conditions, and provides methods to update
    and query the current score.
    """

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize a new Score instance.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._max_bricks = 0

    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: Number of points to add to the current score
        """
        self._score += points

    def increment_bricks_destroyed(self) -> None:
        """
        Increment the count of destroyed bricks.
        
        This method should be called each time a brick is successfully destroyed.
        """
        self._bricks_destroyed += 1

    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the game.
        
        Args:
            count: Total number of bricks in the level
        """
        self._max_bricks = count

    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            The current score value
        """
        return self._score

    def get_bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed so far.
        
        Returns:
            Number of bricks destroyed
        """
        return self._bricks_destroyed

    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        A win occurs when all bricks have been destroyed.
        
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return self._max_bricks > 0 and self._bricks_destroyed >= self._max_bricks

    def is_lose(self) -> bool:
        """
        Check if the player has lost the game.
        
        A loss condition is not explicitly defined here since the game
        would typically end when the ball falls below the paddle.
        This method is provided for completeness and future extension.
        
        Returns:
            Always returns False in this implementation
        """
        # Loss condition would typically be checked elsewhere
        # such as when ball goes below paddle
        return False

    def reset(self) -> None:
        """
        Reset the score and brick counts to initial values.
        """
        self._score = 0
        self._bricks_destroyed = 0
        self._max_bricks = 0