"""
Game state management module for the tank battle game.

This module implements the logic for updating and managing the game state.
"""

from typing import Tuple, Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision


class State:
    """Manages the game state including tracking tanks, projectiles, and game progress."""
    
    def __init__(self) -> None:
        """Initialize the game state manager."""
        self._game_over: bool = False
        self._winner: Optional[str] = None
    
    def update(self, tank: Tank, projectile: Projectile, collision: Collision) -> None:
        """Update the game state based on current game entities and their interactions.
        
        Args:
            tank (Tank): The main tank in the game.
            projectile (Projectile): The current projectile in the game.
            collision (Collision): The collision detector instance.
        """
        # Check if the game is already over
        if self._game_over:
            return
        
        # Check for collisions between tank and projectile
        if collision.detect_tank_projectile_collision(tank, projectile):
            # Game over condition - tank has been hit
            self._game_over = True
            self._winner = "Projectile" if not tank.is_destroyed() else "Tank"
    
    def is_game_over(self) -> bool:
        """Check if the game has ended.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self._game_over
    
    def get_winner(self) -> Optional[str]:
        """Get the winner of the game.
        
        Returns:
            Optional[str]: The winner of the game ("Tank", "Projectile") or None if no winner.
        """
        return self._winner