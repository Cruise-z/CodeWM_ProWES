"""
Collision detection module for the tank battle game.

This module implements the collision detection logic between game entities.
"""

from typing import Tuple
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game entities."""

    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up default parameters for collision detection.
        """
        self.collision_distance = 10.0

    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """
        Detect collision between tank and projectile.
        
        Args:
            tank: The tank object to check collision against
            projectile: The projectile object to check collision against
            
        Returns:
            bool: True if collision is detected, False otherwise
        """
        # Get positions of tank and projectile
        tank_x, tank_y = tank.x, tank.y
        proj_x, proj_y, _ = projectile.get_collision_info()
        
        # Calculate distance between tank and projectile
        distance_squared = (tank_x - proj_x) ** 2 + (tank_y - proj_y) ** 2
        
        # Check if distance is less than collision threshold
        return distance_squared < self.collision_distance ** 2