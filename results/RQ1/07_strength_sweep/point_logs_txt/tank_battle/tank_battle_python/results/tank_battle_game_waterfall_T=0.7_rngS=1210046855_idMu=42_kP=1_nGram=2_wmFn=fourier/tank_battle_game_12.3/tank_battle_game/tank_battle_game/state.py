"""
Game state update module for the tank battle game.

This module implements the State class which handles game state updates
based on the current game objects like tanks and projectiles.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class State:
    """
    Handles game state updates and management.
    
    This class provides methods to update the overall game state
    based on the current positions and statuses of game objects.
    """
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up default parameters for game state tracking.
        """
        self.score = 0
        self.game_over = False
    
    def update(self, tank: Tank, projectile: Optional[Projectile]) -> None:
        """
        Update the game state based on current game objects.
        
        Args:
            tank: The main tank in the game
            projectile: The current projectile, if any
        """
        # Check if game should end (simple example condition)
        if self._should_end_game(tank, projectile):
            self.game_over = True
            return
        
        # Update score (simple example - increment when projectile is active)
        if projectile and projectile.active:
            self.score += 1
    
    def _should_end_game(self, tank: Tank, projectile: Optional[Projectile]) -> bool:
        """
        Determine if the game should end based on current conditions.
        
        Args:
            tank: The main tank in the game
            projectile: The current projectile, if any
            
        Returns:
            True if game should end, False otherwise
        """
        # Example end condition: tank moved too far
        # In a real implementation, this could check more complex conditions
        if tank.x > 200 or tank.y > 200:
            return True
            
        # Example end condition: projectile went off-screen
        if projectile and not projectile.active:
            return True
            
        return False