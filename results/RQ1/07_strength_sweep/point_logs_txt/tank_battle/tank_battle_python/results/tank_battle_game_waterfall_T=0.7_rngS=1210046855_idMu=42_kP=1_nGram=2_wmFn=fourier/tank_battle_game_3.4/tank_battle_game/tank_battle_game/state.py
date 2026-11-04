"""
Game state management module for the tank battle game.

This module implements the game state logic including initialization,
updating game state, and managing game over conditions.
"""

from typing import Optional


class State:
    """
    Manages the overall game state including score and game over status.
    
    This class encapsulates the game's state information and provides
    methods to update and manage the game lifecycle.
    """
    
    def __init__(self) -> None:
        """Initialize the game state with default values."""
        self.score: int = 0
        self.game_over: bool = False
        self.max_score: int = 100
    
    def initialize(self) -> None:
        """
        Initialize the game state.
        
        Sets up the initial state of the game including resetting score
        and game over status.
        """
        self.score = 0
        self.game_over = False
    
    def update_score(self) -> None:
        """
        Update the game score when a collision occurs.
        
        Increases the score and checks if the game should end based on
        reaching the maximum score.
        """
        self.score += 10
        if self.score >= self.max_score:
            self.game_over = True
    
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self.game_over
    
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: The current score of the game.
        """
        return self.score
    
    def set_game_over(self, game_over: bool) -> None:
        """
        Set the game over status.
        
        Args:
            game_over (bool): New game over status.
        """
        self.game_over = game_over