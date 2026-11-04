"""
Game state update module for the tank battle game.

This module implements the State class which handles game state updates
based on the current state of tanks and projectiles in the game.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class State:
    """Handles updating the game state based on tank and projectile conditions."""
    
    def __init__(self) -> None:
        """
        Initialize the state manager.
        
        Sets up any necessary state for managing game states.
        """
        self._game_over: bool = False
        self._score: int = 0
        
    def update(self, tank: Tank, projectile: Optional[Projectile]) -> None:
        """
        Update the game state based on the current tank and projectile.
        
        Args:
            tank (Tank): The current tank in the game.
            projectile (Optional[Projectile]): The current projectile, if any.
        """
        # Check if game should end (simplified logic)
        if tank._health <= 0:  # Accessing private attribute for simplicity
            self._game_over = True
            
        # Update score based on projectile activity
        if projectile is not None and not projectile.is_active():
            self._score += 10
            
        # Additional state updates could be added here
        # For example: updating player stats, level progression, etc.