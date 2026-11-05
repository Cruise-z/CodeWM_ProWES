"""
Collision detection module for the tank battle game.

This module implements the collision detection logic between game entities.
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
            True if a collision is detected, False otherwise.
        """
        # Simple distance-based collision detection
        tank_x, tank_y = tank.position
        proj_x, proj_y = projectile.position
        
        # Calculate the distance between tank and projectile
        distance_squared = (tank_x - proj_x) ** 2 + (tank_y - proj_y) ** 2
        
        # Assume collision radius of 1.0 for simplicity
        collision_radius = 1.0
        collision_threshold = collision_radius ** 2
        
        return distance_squared <= collision_threshold