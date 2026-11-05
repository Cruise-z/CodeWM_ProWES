"""
Game state management module for the tank battle game.

This module implements the logic for updating and managing the game state.
"""

from typing import Tuple, Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision


class State:
    """Manages the game state including tanks, projectiles, and game conditions."""
    
    def __init__(self) -> None:
        """Initialize the game state manager."""
        self._game_over: bool = False
        self._winner: Optional[str] = None
    
    def update(self, tank: Tank, projectile: Projectile, collision: Collision, 
               boundary_x: float = 100.0, boundary_y: float = 100.0) -> None:
        """Update the game state based on current game entities and conditions.
        
        Args:
            tank (Tank): The main tank in the game.
            projectile (Projectile): The current projectile in play.
            collision (Collision): The collision detector instance.
            boundary_x (float): X boundary of the game area. Defaults to 100.0.
            boundary_y (float): Y boundary of the game area. Defaults to 100.0.
        """
        # Check if game is already over
        if self._game_over:
            return
        
        # Check if projectile hit boundary
        if collision.detect_projectile_boundary_collision(projectile, boundary_x, boundary_y):
            projectile.set_active(False)
        
        # Check if tank hit boundary
        if collision.detect_tank_boundary_collision(tank, boundary_x, boundary_y):
            tank.take_damage(10)  # Tank takes damage for hitting boundary
        
        # Check tank-projectile collision
        if collision.detect_tank_projectile_collision(tank, projectile):
            # This case should be handled by projectile.interact() method
            # but we include it here as an additional safety check
            pass
        
        # Check win/lose conditions
        if tank.is_destroyed():
            self._game_over = True
            self._winner = "Opponent"
    
    def is_game_over(self) -> bool:
        """Check if the game has ended.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self._game_over
    
    def get_winner(self) -> Optional[str]:
        """Get the winner of the game.
        
        Returns:
            Optional[str]: The name of the winner, or None if no winner yet.
        """
        return self._winner
    
    def reset(self) -> None:
        """Reset the game state to initial conditions."""
        self._game_over = False
        self._winner = None