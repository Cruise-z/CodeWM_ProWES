"""
Collision detection module for the tank battle game.

This module implements the collision detection logic for the game.
"""

from typing import Tuple, List


class Collision:
    """
    Handles collision detection between game entities.
    
    This class provides methods to detect collisions between different game objects
    such as tanks, projectiles, and obstacles.
    """
    
    def detect(self, tank_position: Tuple[float, float], 
               projectile_position: Tuple[float, float],
               tank_radius: float = 1.0, 
               projectile_radius: float = 0.5) -> bool:
        """
        Detect collision between tank and projectile.
        
        Args:
            tank_position: The (x, y) position of the tank.
            projectile_position: The (x, y) position of the projectile.
            tank_radius: The radius of the tank (default: 1.0).
            projectile_radius: The radius of the projectile (default: 0.5).
            
        Returns:
            bool: True if collision detected, False otherwise.
        """
        # Calculate distance between tank and projectile
        dx = tank_position[0] - projectile_position[0]
        dy = tank_position[1] - projectile_position[1]
        distance_squared = dx * dx + dy * dy
        
        # Calculate sum of radii
        radii_sum = tank_radius + projectile_radius
        
        # Check if distance is less than or equal to sum of radii
        return distance_squared <= radii_sum * radii_sum