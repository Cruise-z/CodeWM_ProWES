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
        """Initialize the collision detector."""
        pass
    
    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """Detect if a collision occurs between the tank and projectile.
        
        Args:
            tank: The tank object to check for collision.
            projectile: The projectile object to check for collision.
            
        Returns:
            bool: True if a collision is detected, False otherwise.
        """
        # Simple distance-based collision detection
        tank_x, tank_y = tank._position
        proj_x, proj_y = projectile._position
        
        # Calculate distance between tank and projectile
        distance_squared = (tank_x - proj_x) ** 2 + (tank_y - proj_y) ** 2
        
        # Define collision threshold (radius sum of tank and projectile)
        # For simplicity, we assume both have unit radius
        collision_threshold_squared = 2.0  # 1^2 + 1^2
        
        return distance_squared <= collision_threshold_squared