"""
Game state management module for the tank battle game.

This module implements the game state updates and management logic.
"""

from typing import Optional


class State:
    """Manages the overall game state including score and game over conditions."""
    
    def __init__(self) -> None:
        """Initialize the game state with default values."""
        self.score: int = 0
        self.game_over: bool = False
        
    def initialize(self) -> None:
        """
        Initialize the game state at the start of a new game.
        
        Sets up initial game state values.
        """
        self.score = 0
        self.game_over = False
        
    def update_score(self) -> None:
        """
        Update the game score when a projectile hits a tank.
        
        Increases the score by 1 point.
        """
        self.score += 1
        
    def is_game_over(self) -> bool:
        """
        Check if the game has ended.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self.game_over
        
    def update(self) -> None:
        """
        Update the game state during each frame.
        
        This method is called every frame to update game state logic.
        For this simple implementation, it does nothing.
        """
        pass