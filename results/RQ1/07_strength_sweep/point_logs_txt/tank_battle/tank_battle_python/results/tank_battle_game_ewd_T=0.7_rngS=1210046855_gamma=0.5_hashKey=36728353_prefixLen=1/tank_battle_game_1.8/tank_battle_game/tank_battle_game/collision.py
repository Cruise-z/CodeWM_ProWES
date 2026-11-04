"""
Collision detection module for the tank battle game.

This module implements collision checking logic between game entities.
"""

from typing import Tuple, List
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game entities."""
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up any necessary collision detection parameters.
        """
        pass
    
    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """
        Detect collision between a tank and a projectile.
        
        Args:
            tank: The tank entity to check for collision.
            projectile: The projectile entity to check for collision.
            
        Returns:
            bool: True if collision occurs, False otherwise.
        """
        # Calculate distance between tank and projectile positions
        tank_x, tank_y = tank._position
        proj_x, proj_y = projectile._position
        
        # Simple distance-based collision detection
        distance_squared = (tank_x - proj_x) ** 2 + (tank_y - proj_y) ** 2
        
        # Define collision radius threshold
        collision_radius = 1.0
        
        # Return True if distance is less than or equal to collision radius
        return distance_squared <= collision_radius ** 2