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
        
        Sets up default game state parameters.
        """
        self.score: int = 0
        self.game_over: bool = False
        
    def update(self, tank: Tank, projectile: Optional[Projectile]) -> None:
        """
        Update the game state based on current game objects.
        
        Args:
            tank: The tank object in the game
            projectile: The projectile object in the game, or None if no projectile exists
        """
        # Example state update logic
        # In a real implementation, this might:
        # - Update scores
        # - Check win/lose conditions
        # - Manage game timers
        # - Track projectile lifetime
        
        # For now, we'll just increment score if a projectile exists
        if projectile is not None:
            self.score += 1
            
        # Simple game over condition (example)
        if self.score > 10:
            self.game_over = True