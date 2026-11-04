"""
Game state update module for the tank battle game.

This module implements the logic for updating the game state based on
the current positions and statuses of game objects.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class State:
    """Handles updating the game state based on game objects."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up default parameters for game state management.
        """
        # Game state tracking
        self.score = 0
        self.game_over = False
        
    def update(self, tank: Tank, projectile: Optional[Projectile]) -> None:
        """
        Update the game state based on current game objects.
        
        Args:
            tank: The tank object in the game
            projectile: The projectile object in the game (can be None)
        """
        # In a real implementation, this would update various game state properties
        # such as score, health, game over conditions, etc.
        
        # Example: Increase score when a projectile is fired
        if projectile is not None:
            self.score += 1
            
        # Example: Check for game over conditions
        # For simplicity, we'll just check if tank has moved significantly
        # In a real game, this would be more complex
        if tank.x > 100.0 or tank.y > 100.0:
            self.game_over = True