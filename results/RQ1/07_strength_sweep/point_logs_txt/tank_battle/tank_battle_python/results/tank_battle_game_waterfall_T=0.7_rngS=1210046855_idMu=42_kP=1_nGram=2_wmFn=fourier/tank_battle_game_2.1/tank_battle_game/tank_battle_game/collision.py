"""
Collision detection module for the tank battle game.

This module implements the collision detection logic between game entities
such as tanks and projectiles.
"""

from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game entities."""

    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """
        Detect collision between a tank and a projectile.
        
        Args:
            tank: The tank entity to check for collision
            projectile: The projectile entity to check for collision
            
        Returns:
            bool: True if collision is detected, False otherwise
        """
        # Check if projectile is active before detecting collision
        if not projectile.active:
            return False
            
        # Calculate distance between projectile and tank
        dx = projectile.x - tank.x
        dy = projectile.y - tank.y
        distance_squared = dx * dx + dy * dy
        
        # Assume tank has a radius of 20 units for collision purposes
        tank_radius = 20.0
        collision_distance_squared = tank_radius * tank_radius
        
        # Return whether collision occurred
        return distance_squared <= collision_distance_squared