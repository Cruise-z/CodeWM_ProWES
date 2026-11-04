"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles collision detection
between game objects such as projectiles and tanks.
"""

from typing import Optional
from tank_battle_game.projectile import Projectile
from tank_battle_game.tank import Tank


class Collision:
    """Handles collision detection between game objects."""

    def detect(self, projectile: Optional[Projectile], tank: Tank) -> bool:
        """
        Detect if a projectile has collided with a tank.
        
        Args:
            projectile (Optional[Projectile]): The projectile to check for collision.
            tank (Tank): The tank to check for collision.
            
        Returns:
            bool: True if collision detected, False otherwise.
        """
        # If no projectile exists, no collision is possible
        if projectile is None:
            return False
        
        # Get projectile position
        proj_x, proj_y = projectile.get_position()
        
        # Get tank position
        tank_x, tank_y = tank.x, tank.y
        
        # Simple distance-based collision detection
        # Calculate the distance between projectile and tank
        distance_squared = (proj_x - tank_x) ** 2 + (proj_y - tank_y) ** 2
        
        # Define collision radius threshold
        collision_radius = 10.0
        
        # Return whether distance is less than or equal to collision radius
        return distance_squared <= collision_radius ** 2