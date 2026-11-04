"""
Score module for the Brick Breaker game.

This module defines the Score class which handles the player's score
and determines win/loss conditions.
"""

from typing import Optional


class Score:
    """
    Represents the score in the Brick Breaker game.
    
    The score tracks points earned by destroying bricks and determines
    whether the player has won or lost the game.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score (int): The starting score for the game.
        """
        self._score = initial_score
        self._max_points = 0

    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points (int): Points to add to the current score.
        """
        self._score += points

    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score.
        """
        return self._score

    def set_max_points(self, max_points: int) -> None:
        """
        Set the maximum possible points in the game.
        
        Args:
            max_points (int): The total points available in the game.
        """
        self._max_points = max_points

    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            bool: True if all bricks have been destroyed, False otherwise.
        """
        return self._max_points > 0 and self._score >= self._max_points

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.
        
        Note: In this basic implementation, loss condition is not defined.
        This method always returns False.
        
        Returns:
            bool: True if the player has lost, False otherwise.
        """
        # Basic implementation - no loss condition defined
        return False

    def reset(self) -> None:
        """
        Reset the score to zero.
        """
        self._score = 0