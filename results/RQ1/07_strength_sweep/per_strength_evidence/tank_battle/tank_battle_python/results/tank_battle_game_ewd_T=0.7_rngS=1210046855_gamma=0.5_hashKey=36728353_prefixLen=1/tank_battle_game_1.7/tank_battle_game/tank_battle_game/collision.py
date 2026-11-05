"""
Collision detection module for the tank battle game.

This module implements the collision checking logic between game entities.
"""

from typing import Tuple, List
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game entities."""
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up the collision detection system with default parameters.
        """
        pass
    
    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """
        Detect collision between tank and projectile.
        
        Args:
            tank: The tank entity to check collision against.
            projectile: The projectile entity to check collision against.
            
        Returns:
            bool: True if collision is detected, False otherwise.
        """
        # Simple distance-based collision detection
        tank_x, tank_y = tank._position
        proj_x, proj_y = projectile._position
        
        # Calculate squared distance to avoid sqrt operation
        dx = tank_x - proj_x
        dy = tank_y - proj_y
        distance_squared = dx * dx + dy * dy
        
        # Assume tank radius is 1.0 and projectile radius is 0.5
        # Collision occurs if distance is less than sum of radii
        collision_distance_squared = (1.0 + 0.5) ** 2
        
        return distance_squared <= collision_distance_squared