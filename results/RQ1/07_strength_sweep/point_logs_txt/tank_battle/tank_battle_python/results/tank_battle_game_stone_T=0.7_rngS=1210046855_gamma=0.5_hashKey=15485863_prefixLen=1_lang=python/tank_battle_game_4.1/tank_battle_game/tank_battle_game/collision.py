"""
Collision detection module for the tank battle game.

This module implements the collision checking logic between game elements
such as tanks and projectiles.
"""

from typing import Tuple


class Collision:
    """Handles collision detection between game elements."""
    
    def detect(self, tank_position: Tuple[float, float], 
               projectile_position: Tuple[float, float], 
               collision_threshold: float = 1.0) -> bool:
        """
        Detect if a collision occurs between tank and projectile.
        
        Args:
            tank_position: Current position of the tank as (x, y) tuple
            projectile_position: Current position of the projectile as (x, y) tuple
            collision_threshold: Distance threshold for considering a collision
            
        Returns:
            bool: True if collision is detected, False otherwise
        """
        # Calculate Euclidean distance between tank and projectile
        dx = tank_position[0] - projectile_position[0]
        dy = tank_position[1] - projectile_position[1]
        distance = (dx ** 2 + dy ** 2) ** 0.5
        
        # Return True if distance is less than or equal to threshold
        return distance <= collision_threshold