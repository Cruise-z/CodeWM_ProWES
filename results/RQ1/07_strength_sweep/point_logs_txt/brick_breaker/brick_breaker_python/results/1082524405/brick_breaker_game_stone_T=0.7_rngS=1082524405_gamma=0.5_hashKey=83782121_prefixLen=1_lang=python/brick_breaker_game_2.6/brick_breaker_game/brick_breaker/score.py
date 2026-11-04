"""
Score management for the Brick Breaker game.

This module defines the Score class which handles the player's score
tracking, updating, and win/loss condition checks.
"""

from typing import Optional


class Score:
    """
    Manages the score and game state for the Brick Breaker game.
    
    This class tracks the player's score and determines when the game
    has been won or lost based on brick destruction and ball life.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score: The starting score for the game (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._max_bricks = 0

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
            int: Number of bricks that have been destroyed
        """
        return self._bricks_destroyed

    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the level.
        
        Args:
            count: Total number of bricks in the level
        """
        self._max_bricks = count

    def update(self, points: int = 10) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: Points to add to the score (default: 10)
        """
        self._score += points

    def increment_bricks_destroyed(self) -> None:
        """
        Increment the count of destroyed bricks.
        """
        self._bricks_destroyed += 1

    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        The player wins when all bricks have been destroyed.
        
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._max_bricks

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.
        
        The player loses when the ball falls below the paddle.
        This method should be called when the ball position indicates a loss.
        
        Returns:
            bool: Always returns False in this basic implementation
        """
        # In a more complex game, this would check if the ball has fallen
        # below the paddle. For now, we assume the game continues until
        # bricks are destroyed.
        return False