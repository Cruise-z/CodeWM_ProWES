"""
Score tracking and win/loss conditions for the brick breaker game.

This module defines the Score class responsible for managing the player's score
and determining game end conditions.
"""

from typing import List


class Score:
    """
    Represents the score in the brick breaker game.
    
    The score tracks points earned by destroying bricks and determines
    whether the player has won or lost the game.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize the score with an optional starting value.
        
        Args:
            initial_score: The initial score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0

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

    def update(self, points: int = 10) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: Points to add to the score (default: 10)
        """
        self._score += points
        self._bricks_destroyed += 1

    def is_win(self, total_bricks: int) -> bool:
        """
        Check if the player has won the game.
        
        A player wins when all bricks have been destroyed.
        
        Args:
            total_bricks: Total number of bricks in the game
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= total_bricks

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.
        
        A player loses when the ball falls below the paddle.
        This method currently returns False as loss condition
        is handled elsewhere in the game loop.
        
        Returns:
            bool: False as loss condition is managed externally
        """
        # Loss condition would typically be checked in the game loop
        # when the ball goes below the paddle
        return False