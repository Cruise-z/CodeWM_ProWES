"""
Score tracking and win/loss conditions for the brick breaker game.

This module defines the Score class which handles scoring logic
and determines when the game is won or lost.
"""

from typing import Optional


class Score:
    """
    Represents the score tracking system in the brick breaker game.
    
    This class manages the player's score and determines game win/loss conditions.
    """
    
    def __init__(self, initial_score: int = 0):
        """
        Initialize the score tracker with an optional initial score.
        
        Args:
            initial_score (int): Starting score value (default: 0)
        """
        self._score = initial_score
        self._max_bricks = 0
        self._bricks_destroyed = 0
    
    @property
    def value(self) -> int:
        """
        Get the current score value.
        
        Returns:
            int: Current score
        """
        return self._score
    
    @property
    def max_bricks(self) -> int:
        """
        Get the total number of bricks in the game.
        
        Returns:
            int: Maximum possible bricks
        """
        return self._max_bricks
    
    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks that have been destroyed.
        
        Returns:
            int: Number of destroyed bricks
        """
        return self._bricks_destroyed
    
    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the game.
        
        Args:
            count (int): Total number of bricks
        """
        self._max_bricks = count
        self._bricks_destroyed = 0
    
    def update(self, points: int = 10) -> None:
        """
        Update the score by adding points.
        
        Args:
            points (int): Points to add to the score (default: 10)
        """
        self._score += points
    
    def increment_destroyed(self) -> None:
        """
        Increment the count of destroyed bricks.
        """
        self._bricks_destroyed += 1
    
    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        A win occurs when all bricks have been destroyed.
        
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._max_bricks
    
    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.
        
        A loss occurs when the ball falls below the paddle.
        
        Returns:
            bool: True if the game is lost, False otherwise
        """
        # This method would typically be called with additional context
        # such as ball position, but for now we'll assume it's handled elsewhere
        # In a complete implementation, this might check if ball.y > screen_height
        return False  # Placeholder implementation
    
    def reset(self) -> None:
        """
        Reset the score and brick counters to initial values.
        """
        self._score = 0
        self._bricks_destroyed = 0