"""
Game state management module for the tank battle game.

This module implements the State class with methods to update
the game state based on tank and projectile information.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class State:
    """Manages the overall game state."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up default game state parameters.
        """
        self._score: int = 0
        self._game_over: bool = False
    
    def update(self, tank: Tank, projectile: Optional[Projectile]) -> None:
        """
        Update the game state based on tank and projectile information.
        
        Args:
            tank: The tank object to consider in state update
            projectile: The projectile object to consider in state update
        """
        # Example state update logic - in a real implementation this would be more complex
        # and might include score tracking, win/lose conditions, etc.
        
        # If projectile exists and is inactive, increment score
        if projectile and not projectile.is_active():
            self._score += 1
            
        # Simple game over condition (example)
        if self._score >= 10:
            self._game_over = True
    
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            The current score
        """
        return self._score
    
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise
        """
        return self._game_over