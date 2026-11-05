"""
Game state management module for the tank battle game.

This module implements the game state updates and management logic.
"""

from typing import Optional


class State:
    """Manages the overall game state including score and game over conditions."""
    
    def __init__(self, initial_score: int = 0, max_score: int = 1000) -> None:
        """
        Initialize the game state.
        
        Args:
            initial_score (int): Starting score for the game.
            max_score (int): Maximum score before game ends.
        """
        self._score: int = initial_score
        self._max_score: int = max_score
        self._game_over: bool = False
    
    def initialize(self) -> None:
        """
        Initialize or reset the game state.
        
        Sets up the initial state of the game including score and game over flag.
        """
        self._score = 0
        self._game_over = False
    
    def update_score(self, points: int = 10) -> None:
        """
        Update the game score.
        
        Args:
            points (int): Points to add to the current score.
        """
        self._score += points
        if self._score >= self._max_score:
            self._game_over = True
    
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self._game_over
    
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: Current score of the game.
        """
        return self._score
    
    def set_game_over(self, game_over: bool) -> None:
        """
        Set the game over status.
        
        Args:
            game_over (bool): Whether the game should be marked as over.
        """
        self._game_over = game_over
    
    def get_max_score(self) -> int:
        """
        Get the maximum score allowed before game ends.
        
        Returns:
            int: Maximum score threshold.
        """
        return self._max_score