"""
Collision detection module for the tank battle game.

This module implements the collision checking logic between game entities.
"""

from typing import Tuple, Optional


class Collision:
    """Handles collision detection between game entities."""
    
    def detect(self, tank_x: float, tank_y: float, 
               projectile_x: float, projectile_y: float,
               tolerance: float = 1.0) -> Optional[bool]:
        """Detect if a projectile has collided with a tank.
        
        Args:
            tank_x: The x-coordinate of the tank's position.
            tank_y: The y-coordinate of the tank's position.
            projectile_x: The x-coordinate of the projectile's position.
            projectile_y: The y-coordinate of the projectile's position.
            tolerance: The distance threshold for considering a collision.
            
        Returns:
            True if a collision is detected, None otherwise.
        """
        # Calculate the Euclidean distance between tank and projectile
        distance_squared = (tank_x - projectile_x) ** 2 + (tank_y - projectile_y) ** 2
        
        # Compare with squared tolerance to avoid expensive square root calculation
        if distance_squared <= tolerance ** 2:
            return True
        
        return None