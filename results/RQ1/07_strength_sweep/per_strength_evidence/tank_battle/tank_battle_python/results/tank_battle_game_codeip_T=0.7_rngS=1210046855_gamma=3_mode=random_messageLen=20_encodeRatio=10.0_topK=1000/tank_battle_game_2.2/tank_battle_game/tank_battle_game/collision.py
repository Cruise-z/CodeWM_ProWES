"""
Collision detection module for the tank battle game.

This module implements the collision detection logic for game objects.
"""

from typing import Tuple


class Collision:
    """Handles collision detection between game objects."""
    
    def detect(self, tank_position: Tuple[float, float], 
               projectile_position: Tuple[float, float]) -> bool:
        """
        Detect collision between tank and projectile.
        
        Args:
            tank_position: The position of the tank as (x, y) coordinates.
            projectile_position: The position of the projectile as (x, y) coordinates.
            
        Returns:
            bool: True if collision is detected, False otherwise.
        """
        # Simple distance-based collision detection
        # In a real implementation, this could be more sophisticated
        tank_x, tank_y = tank_position
        proj_x, proj_y = projectile_position
        
        # Calculate Euclidean distance between tank and projectile
        distance_squared = (tank_x - proj_x) ** 2 + (tank_y - proj_y) ** 2
        
        # Assume collision radius of 1.0 units
        collision_radius_squared = 1.0 ** 2
        
        return distance_squared <= collision_radius_squared