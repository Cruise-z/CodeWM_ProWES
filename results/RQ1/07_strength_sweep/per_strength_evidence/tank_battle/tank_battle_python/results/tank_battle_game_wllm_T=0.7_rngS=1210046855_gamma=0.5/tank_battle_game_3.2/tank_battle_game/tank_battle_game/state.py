"""
Game state management module for the tank battle game.

This module implements the logic for updating and managing the game state.
"""

from typing import Tuple, List
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision


class State:
    """Manages the game state including tanks, projectiles, and game progress."""
    
    def __init__(self) -> None:
        """Initialize the game state manager."""
        self._tanks: List[Tank] = []
        self._projectiles: List[Projectile] = []
        self._game_over = False
    
    def update(self, tank: Tank, projectile: Projectile, collision_detector: Collision) -> None:
        """Update the game state based on current game objects and collision detection.
        
        Args:
            tank: The tank object to update state for
            projectile: The projectile object to update state for
            collision_detector: Collision detection instance to check collisions
        """
        # Move the projectile
        projectile.move()
        
        # Check for collisions
        if collision_detector.detect_tank_projectile(tank, projectile):
            # Handle collision - mark projectile as inactive
            projectile.is_active = False
            self._game_over = True
        elif collision_detector.detect_projectile_boundary(projectile):
            # Handle boundary collision - mark projectile as inactive
            projectile.is_active = False
    
    def add_tank(self, tank: Tank) -> None:
        """Add a tank to the game state.
        
        Args:
            tank: Tank object to add
        """
        self._tanks.append(tank)
    
    def add_projectile(self, projectile: Projectile) -> None:
        """Add a projectile to the game state.
        
        Args:
            projectile: Projectile object to add
        """
        self._projectiles.append(projectile)
    
    def get_tanks(self) -> List[Tank]:
        """Get the list of tanks in the game.
        
        Returns:
            List of Tank objects
        """
        return self._tanks.copy()
    
    def get_projectiles(self) -> List[Projectile]:
        """Get the list of projectiles in the game.
        
        Returns:
            List of Projectile objects
        """
        return self._projectiles.copy()
    
    def is_game_over(self) -> bool:
        """Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise
        """
        return self._game_over
    
    def reset(self) -> None:
        """Reset the game state to initial conditions."""
        self._tanks.clear()
        self._projectiles.clear()
        self._game_over = False