"""
Score tracking and win/loss conditions for the brick breaker game.

This module handles the scoring system and determines when the game is won
or lost based on brick destruction and ball loss.
"""

from typing import Optional


class Score:
    """
    Tracks the player's score and game state in the brick breaker game.
    
    This class manages the current score, checks for win/loss conditions,
    and updates the score based on brick destruction.
    """
    
    def __init__(self, initial_score: int = 0):
        """
        Initialize the score tracker.
        
        Args:
            initial_score: Starting score for the game (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._total_bricks = 0
    
    @property
    def value(self) -> int:
        """
        Get the current score.
        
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
    def total_bricks(self) -> int:
        """
        Get the total number of bricks in the game.
        
        Returns:
            int: Total number of bricks
        """
        return self._total_bricks
    
    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the game.
        
        Args:
            count: Total number of bricks
        """
        self._total_bricks = count
    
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
            bool: True if all bricks have been destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._total_bricks
    
    def is_loss(self, lives: int) -> bool:
        """
        Check if the player has lost the game.
        
        Args:
            lives: Current number of lives remaining
            
        Returns:
            bool: True if no lives remain, False otherwise
        """
        return lives <= 0
    
    def reset(self) -> None:
        """
        Reset the score and brick counters.
        """
        self._score = 0
        self._bricks_destroyed = 0
        self._total_bricks = 0