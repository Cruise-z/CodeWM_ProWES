"""
Collision detection module for the tank battle game.

This module implements the collision detection logic between projectiles and tanks.
"""

from typing import Optional
from tank_battle_game.projectile import Projectile
from tank_battle_game.tank import Tank


class Collision:
    """Handles collision detection between game objects."""

    def detect(self, projectile: Optional[Projectile], tank: Tank) -> bool:
        """
        Detect if a projectile collides with a tank.

        Args:
            projectile (Optional[Projectile]): The projectile to check for collision.
            tank (Tank): The tank to check for collision.

        Returns:
            bool: True if collision is detected, False otherwise.
        """
        # If no projectile exists, no collision is possible
        if projectile is None:
            return False
            
        # Get projectile position
        proj_x, proj_y = projectile.get_position()
        
        # Get tank position (simplified as single point for collision detection)
        # In a real implementation, this would consider tank dimensions
        tank_x = tank._x  # Accessing private attribute for simplicity in this context
        tank_y = tank._y  # Accessing private attribute for simplicity in this context
        
        # Simple distance-based collision detection
        # This is a basic implementation - in a real game, you'd want more sophisticated collision detection
        distance_squared = (proj_x - tank_x) ** 2 + (proj_y - tank_y) ** 2
        
        # Define a collision radius (simplified for this example)
        collision_radius = 5.0
        
        return distance_squared <= collision_radius ** 2