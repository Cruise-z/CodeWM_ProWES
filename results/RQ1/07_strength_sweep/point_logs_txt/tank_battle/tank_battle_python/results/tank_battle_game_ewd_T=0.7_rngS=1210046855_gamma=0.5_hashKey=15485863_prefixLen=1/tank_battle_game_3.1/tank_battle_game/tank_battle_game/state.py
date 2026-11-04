"""
Game state update module for the tank battle game.

This module implements the State class which handles game state updates
and management during the game lifecycle.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class State:
    """Handles game state updates and management."""
    
    def __init__(self) -> None:
        """
        Initialize the state manager.
        
        Sets up any necessary state for game state management.
        """
        self._game_over: bool = False
        self._score: int = 0
        
    def update(self, tank: Tank, projectile: Optional[Projectile]) -> None:
        """
        Update the game state based on current game objects.
        
        Args:
            tank (Tank): The tank in the game.
            projectile (Optional[Projectile]): The current projectile, if any.
        """
        # Check if game should end (simplified condition)
        if tank._health <= 0:  # Accessing protected member for simplicity
            self._game_over = True
            
        # Update score based on projectile activity
        if projectile is not None and not projectile.is_active():
            self._score += 10
            
        # Reset projectile if it's no longer active
        # Note: This is handled in game.py, but keeping here for completeness
        # In a real implementation, this might be handled differently
        if projectile is not None and not projectile.is_active():
            # The projectile is handled by game.py, so we just note the score update
            pass
            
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
            int: The current score.
        """
        return self._score