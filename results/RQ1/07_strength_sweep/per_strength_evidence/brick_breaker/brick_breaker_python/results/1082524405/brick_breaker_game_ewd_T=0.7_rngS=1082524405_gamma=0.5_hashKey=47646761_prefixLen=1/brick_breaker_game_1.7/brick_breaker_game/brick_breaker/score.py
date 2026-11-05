"""
Score tracking and game end conditions for the Brick Breaker game.

This module defines the Score class which handles scoring logic,
win/loss conditions, and score updates based on game events.
"""

from typing import Optional


class Score:
    """
    Represents the score tracking system in the Brick Breaker game.
    
    This class manages the player's score, tracks game progress,
    and determines win/loss conditions based on brick destruction.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize the score tracking system.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._total_bricks = 0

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

    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the level.
        
        Args:
            count: Total number of bricks in the level
        """
        self._total_bricks = count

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
        
        This method should be called whenever a brick is successfully destroyed.
        """
        self._bricks_destroyed += 1

    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        A win occurs when all bricks have been destroyed.
        
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return self._total_bricks > 0 and self._bricks_destroyed >= self._total_bricks

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.
        
        A loss occurs when the ball falls below the paddle.
        This method is a placeholder as the actual loss condition
        is handled in the game loop based on ball position.
        
        Returns:
            False by default since loss condition is managed elsewhere
        """
        # Loss condition is determined by game logic, not score
        return False