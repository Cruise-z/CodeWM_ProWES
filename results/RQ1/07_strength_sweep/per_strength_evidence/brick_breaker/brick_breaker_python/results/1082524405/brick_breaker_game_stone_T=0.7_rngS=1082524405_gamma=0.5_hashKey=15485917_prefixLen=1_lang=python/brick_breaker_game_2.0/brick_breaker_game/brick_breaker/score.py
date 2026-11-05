"""
Score tracking and win/loss conditions for the brick breaker game.

This module defines the Score class responsible for managing the player's score
and determining game end conditions.
"""

from typing import Optional


class Score:
    """
    Represents the score tracking system in the brick breaker game.
    
    This class manages the player's score and determines when the game
    should end based on winning or losing conditions.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize the score tracker with an optional starting score.
        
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
        Get the number of bricks destroyed.
        
        Returns:
            int: Number of bricks destroyed
        """
        return self._bricks_destroyed

    @property
    def max_bricks(self) -> int:
        """
        Get the maximum number of bricks in the game.
        
        Returns:
            int: Maximum number of bricks
        """
        return self._max_bricks

    def set_max_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the game.
        
        Args:
            count: Total number of bricks
        """
        self._max_bricks = count

    def update(self, points: int = 10) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: Points to add to the score (default: 10)
        """
        self._score += points
        self._bricks_destroyed += 1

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
        
        Note: This implementation assumes loss condition is handled
        elsewhere in the game loop (e.g., ball falling below paddle).
        
        Returns:
            bool: Always returns False in this basic implementation
        """
        # Loss condition would typically be checked elsewhere in the game loop
        # such as when the ball falls below the paddle
        return False