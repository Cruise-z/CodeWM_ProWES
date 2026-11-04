"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles collision detection
between game entities such as tanks and projectiles.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game entities."""

    def detect(self, tank: Tank, projectile: Optional[Projectile]) -> bool:
        """
        Detect collision between tank and projectile.
        
        Args:
            tank: The tank entity
            projectile: The projectile entity (can be None)
            
        Returns:
            True if collision is detected, False otherwise
        """
        # If there's no projectile, no collision is possible
        if projectile is None:
            return False
            
        # Simple distance-based collision detection
        # In a real game, this would be more sophisticated
        dx = tank.x - projectile.x
        dy = tank.y - projectile.y
        distance_squared = dx * dx + dy * dy
        
        # Assume a collision radius of 1.0 for simplicity
        # In practice, this would depend on tank/projectile size
        collision_radius_squared = 1.0 * 1.0
        
        return distance_squared <= collision_radius_squared