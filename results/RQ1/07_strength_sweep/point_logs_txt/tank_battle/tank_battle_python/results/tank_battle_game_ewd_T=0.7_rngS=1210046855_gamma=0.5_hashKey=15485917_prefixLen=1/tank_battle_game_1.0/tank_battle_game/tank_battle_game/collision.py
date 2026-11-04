"""
Collision detection module for the tank battle game.

This module implements the collision detection logic between game entities.
"""

from typing import Tuple


class Collision:
    """
    Handles collision detection between game entities.
    
    This class provides methods to detect when different game objects
    intersect or come into contact with each other.
    """

    def __init__(self) -> None:
        """
        Initialize the collision detector with default settings.
        """
        pass

    def detect(self, tank_position: Tuple[float, float], 
               projectile_position: Tuple[float, float],
               tank_radius: float = 1.0,
               projectile_radius: float = 0.5) -> bool:
        """
        Detect collision between tank and projectile.
        
        Args:
            tank_position (Tuple[float, float]): The x,y coordinates of the tank.
            projectile_position (Tuple[float, float]): The x,y coordinates of the projectile.
            tank_radius (float): The radius of the tank for collision detection.
            projectile_radius (float): The radius of the projectile for collision detection.
            
        Returns:
            bool: True if collision detected, False otherwise.
        """
        # Calculate distance between tank and projectile
        tank_x, tank_y = tank_position
        proj_x, proj_y = projectile_position
        
        # Simple distance-based collision detection
        dx = tank_x - proj_x
        dy = tank_y - proj_y
        distance_squared = dx * dx + dy * dy
        
        # Compare with sum of radii squared
        radii_sum = tank_radius + projectile_radius
        return distance_squared <= radii_sum * radii_sum