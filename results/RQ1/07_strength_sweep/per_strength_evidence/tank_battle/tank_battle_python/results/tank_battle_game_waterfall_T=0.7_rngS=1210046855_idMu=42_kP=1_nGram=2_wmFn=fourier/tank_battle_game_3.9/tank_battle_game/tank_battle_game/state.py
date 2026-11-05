"""
Game state management module for the tank battle game.

This module implements the game state updates and manages the overall game progress.
"""

from typing import Optional


class State:
    """
    Manages the game state including score, game over conditions, and initialization.
    
    This class encapsulates the state of the game and provides methods to
    update and manage various game aspects like scoring and win/lose conditions.
    """
    
    def __init__(self) -> None:
        """Initialize the game state with default values."""
        self.score: int = 0
        self.game_over: bool = False
        self.max_score: int = 100
    
    def initialize(self) -> None:
        """
        Initialize the game state.
        
        Sets up the initial state of the game including score and game over status.
        """
        self.score = 0
        self.game_over = False
    
    def update_score(self) -> None:
        """
        Update the game score when a projectile hits a target.
        
        Increases the score by 10 points. If the score reaches the maximum,
        the game ends.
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
            game_over (bool): The new game over status.
        """
        self.game_over = game_over
    
    def update(self) -> None:
        """
        Update the game state.
        
        This method performs any necessary updates to the game state during each frame.
        In this basic implementation, it does nothing but can be extended for more complex
        state management in future versions.
        """
        pass