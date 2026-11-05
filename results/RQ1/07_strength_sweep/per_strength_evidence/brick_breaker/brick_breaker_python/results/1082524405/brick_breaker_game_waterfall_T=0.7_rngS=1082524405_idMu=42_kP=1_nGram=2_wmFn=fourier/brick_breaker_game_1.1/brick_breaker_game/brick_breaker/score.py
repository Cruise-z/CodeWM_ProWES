"""
Score tracking and win/loss rules for the Brick Breaker game.

This module provides the Score class which manages the player's score
and determines game win/loss conditions.
"""

from typing import Optional


class Score:
    """
    Represents the score in the Brick Breaker game.
    
    Tracks the player's score and determines when the game is won or lost.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score (int): The starting score. Defaults to 0.
        """
        self._current_score = initial_score

    @property
    def current_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score.
        """
        return self._current_score

    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points (int): Points to add to the current score.
        """
        self._current_score += points

    def is_win(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """
        Check if the player has won the game.
        
        Args:
            bricks_destroyed (int): Number of bricks destroyed so far.
            total_bricks (int): Total number of bricks in the game.
            
        Returns:
            bool: True if all bricks have been destroyed, False otherwise.
        """
        return bricks_destroyed >= total_bricks

    def is_loss(self, balls_lost: int, max_balls: int) -> bool:
        """
        Check if the player has lost the game.
        
        Args:
            balls_lost (int): Number of balls lost so far.
            max_balls (int): Maximum allowed balls before game over.
            
        Returns:
            bool: True if maximum balls have been lost, False otherwise.
        """
        return balls_lost >= max_balls