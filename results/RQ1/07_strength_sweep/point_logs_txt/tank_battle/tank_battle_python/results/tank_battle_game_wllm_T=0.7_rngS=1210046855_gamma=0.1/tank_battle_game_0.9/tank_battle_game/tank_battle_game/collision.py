"""
Collision detection module for the tank battle game.

This module implements collision detection logic between game objects.
"""

from typing import Tuple
from tank_battle_game.projectile import Projectile
from tank_battle_game.tank import Tank


class Collision:
    """
    Collision detection class for the tank battle game.
    
    This class provides methods to detect collisions between different game objects.
    """

    def detect(self, projectile: Projectile, tank: Tank) -> bool:
        """
        Detect if a projectile has collided with a tank.
        
        Args:
            projectile (Projectile): The projectile to check for collision.
            tank (Tank): The tank to check for collision.
            
        Returns:
            bool: True if there is a collision, False otherwise.
        """
        # Get projectile position
        proj_x, proj_y = projectile.get_position()
        
        # For simplicity, we'll consider a collision if the projectile is
        # within a certain distance from the tank's center
        # In a real implementation, this would be more sophisticated
        tank_x, tank_y = 0.0, 0.0  # Simplified - in reality this would come from tank position
        
        # Simple distance-based collision detection
        distance_squared = (proj_x - tank_x) ** 2 + (proj_y - tank_y) ** 2
        collision_distance_squared = 25.0  # Arbitrary collision radius squared
        
        return distance_squared <= collision_distance_squared