"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles collision detection
between game entities.
"""

from typing import Tuple, List
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game entities."""
    
    def __init__(self) -> None:
        """Initialize the collision detector."""
        pass
    
    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """Detect if a collision occurs between the tank and projectile.
        
        Args:
            tank: The tank entity to check for collision.
            projectile: The projectile entity to check for collision.
            
        Returns:
            bool: True if a collision is detected, False otherwise.
        """
        # Simple distance-based collision detection
        # In a real implementation, this would use more sophisticated methods
        tank_x, tank_y = tank._position
        proj_x, proj_y = projectile._position
        
        # Calculate distance between tank and projectile
        distance_squared = (tank_x - proj_x) ** 2 + (tank_y - proj_y) ** 2
        
        # Assume collision radius of 10 units for both entities
        collision_radius = 10.0
        collision_distance_squared = collision_radius ** 2
        
        return distance_squared <= collision_distance_squared