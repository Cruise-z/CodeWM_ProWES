"""
Score tracking and win/loss conditions for the brick breaker game.

This module defines the Score class which handles scoring points
and determining game win/loss conditions.
"""

from typing import List


class Score:
    """
    Represents the score tracking system in the brick breaker game.
    
    This class manages the player's score and determines when the game
    has been won or lost based on brick destruction and ball loss.
    """
    
    def __init__(self, initial_score: int = 0):
        """
        Initialize the score tracker with an optional starting score.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        
    def update(self, points: int = 10) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: Points to add to the score (default: 10)
        """
        self._score += points
        self._bricks_destroyed += 1
        
    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            Current score value
        """
        return self._score
        
    def get_bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.
        
        Returns:
            Number of bricks destroyed
        """
        return self._bricks_destroyed
        
    def is_win(self, total_bricks: int) -> bool:
        """
        Check if the player has won the game.
        
        A win occurs when all bricks have been destroyed.
        
        Args:
            total_bricks: Total number of bricks in the game
            
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= total_bricks
        
    def is_loss(self, balls_remaining: int) -> bool:
        """
        Check if the player has lost the game.
        
        A loss occurs when no balls remain.
        
        Args:
            balls_remaining: Number of balls left in the game
            
        Returns:
            True if no balls remain, False otherwise
        """
        return balls_remaining <= 0