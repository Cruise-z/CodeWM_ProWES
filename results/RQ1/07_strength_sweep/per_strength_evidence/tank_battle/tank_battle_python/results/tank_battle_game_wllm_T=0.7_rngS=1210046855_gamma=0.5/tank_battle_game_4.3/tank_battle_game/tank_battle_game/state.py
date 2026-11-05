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
            # Handle the collision - this could involve removing the projectile
            # and updating the tank's health, but those are handled in other systems
            pass
        
        # Check if the tank has been destroyed
        if tank.is_destroyed():
            self._game_over = True
            self._winner = "Projectiles"
        
        # Check if the projectile is active and has moved off-screen
        # This is a simple example - in a full game you'd want more sophisticated bounds checking
        if projectile.get_active():
            pos = projectile.get_position()
            # Basic bounds check - if projectile goes beyond certain coordinates, deactivate it
            # This is just an example; actual game might have different rules
            if abs(pos[0]) > 1000 or abs(pos[1]) > 1000:
                projectile.set_active(False)
    
    def is_game_over(self) -> bool:
        """Check if the game has ended.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self._game_over
    
    def get_winner(self) -> Optional[str]:
        """Get the winner of the game.
        
        Returns:
            Optional[str]: The name of the winner if the game is over, None otherwise.
        """
        return self._winner
    
    def reset(self) -> None:
        """Reset the game state to initial conditions."""
        self._game_over = False
        self._winner = None