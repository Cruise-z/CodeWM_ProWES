"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles collision detection
between game objects like tanks and projectiles.
"""

from typing import Tuple, Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game objects."""
    
    def __init__(self) -> None:
        """Initialize the collision detector."""
        pass
    
    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """Detect if a projectile has collided with a tank.
        
        Args:
            tank: The tank object to check collision against
            projectile: The projectile object to check collision with
            
        Returns:
            True if collision is detected, False otherwise
        """
        # Get positions of tank and projectile
        tank_x, tank_y = tank.position
        proj_x, proj_y = projectile.position
        
        # Simple distance-based collision detection
        # In a real game, this would be more sophisticated
        distance_squared = (tank_x - proj_x) ** 2 + (tank_y - proj_y) ** 2
        # Assume collision radius of 1.0 for both tank and projectile
        collision_radius = 1.0
        collision_distance_squared = collision_radius ** 2
        
        return distance_squared <= collision_distance_squared