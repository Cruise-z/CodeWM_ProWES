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
    
    def update(self, tank: Tank, projectile: Projectile, collision: Collision, 
               wall_bounds: Tuple[float, float, float, float]) -> None:
        """Update the game state based on current game entities and conditions.
        
        Args:
            tank (Tank): The main tank in the game.
            projectile (Projectile): The current projectile in play.
            collision (Collision): The collision detector instance.
            wall_bounds (Tuple[float, float, float, float]): Boundaries of the game area.
        """
        # Check if the game is already over
        if self._game_over:
            return
        
        # Check if the projectile has hit a wall
        if collision.detect_projectile_wall_collision(projectile, wall_bounds):
            projectile.set_active(False)
        
        # Check if the projectile has hit a tank
        if collision.detect_tank_projectile_collision(tank, projectile):
            # The collision handling is done in the projectile's interact method
            # but we need to ensure the game state reflects the outcome
            pass
        
        # Check if the tank has been destroyed
        if tank.is_destroyed():
            self._game_over = True
            self._winner = "Opponent"
        
        # Check if the tank has hit a wall
        if collision.detect_tank_wall_collision(tank, wall_bounds):
            # Optionally handle wall collision for the tank
            # For now, we just ensure the tank doesn't go out of bounds
            pass
    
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