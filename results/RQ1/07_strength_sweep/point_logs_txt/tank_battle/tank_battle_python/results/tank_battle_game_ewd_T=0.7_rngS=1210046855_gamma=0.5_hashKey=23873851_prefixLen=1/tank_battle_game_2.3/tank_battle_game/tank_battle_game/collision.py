"""Collision detection module for the tank battle game."""

from typing import Tuple


class Collision:
    """Handles collision detection between game entities."""
    
    def detect(self, tank_pos: Tuple[float, float], 
               projectile_pos: Tuple[float, float]) -> bool:
        """Detect if a collision occurs between tank and projectile.
        
        Args:
            tank_pos: Tuple of (x, y) coordinates for the tank.
            projectile_pos: Tuple of (x, y) coordinates for the projectile.
            
        Returns:
            bool: True if collision detected, False otherwise.
        """
        tank_x, tank_y = tank_pos
        proj_x, proj_y = projectile_pos
        
        # Simple distance-based collision detection
        distance_squared = (tank_x - proj_x) ** 2 + (tank_y - proj_y) ** 2
        # Using a radius of 1.0 for collision detection
        return distance_squared <= 1.0