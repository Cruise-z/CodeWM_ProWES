"""
Score tracking and win/loss rules for the brick breaker game.

This module defines the Score class which handles the player's score
and determines game win/loss conditions.
"""

from typing import Optional


class Score:
    """
    Tracks the player's score and manages win/loss conditions.
    
    The score increases when bricks are destroyed and affects game end conditions.
    """
    
    def __init__(self, initial_value: int = 0):
        """
        Initialize the score tracker.
        
        Args:
            initial_value (int): Starting score value (default: 0)
        """
        self._value = initial_value
        self._max_score: Optional[int] = None
    
    @property
    def value(self) -> int:
        """
        Get the current score value.
        
        Returns:
            int: Current score
        """
        return self._value
    
    @value.setter
    def value(self, new_value: int) -> None:
        """
        Set the score to a new value.
        
        Args:
            new_value (int): New score value
        """
        self._value = new_value
    
    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points (int): Points to add to the current score
        """
        self._value += points
    
    def set_max_score(self, max_score: int) -> None:
        """
        Set the maximum possible score for win condition calculation.
        
        Args:
            max_score (int): Maximum score that can be achieved
        """
        self._max_score = max_score
    
    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            bool: True if the current score equals or exceeds max score, False otherwise
        """
        if self._max_score is None:
            return False
        return self._value >= self._max_score
    
    def is_loss(self, lives: int) -> bool:
        """
        Check if the player has lost the game.
        
        Args:
            lives (int): Current number of lives remaining
            
        Returns:
            bool: True if lives are depleted, False otherwise
        """
        return lives <= 0