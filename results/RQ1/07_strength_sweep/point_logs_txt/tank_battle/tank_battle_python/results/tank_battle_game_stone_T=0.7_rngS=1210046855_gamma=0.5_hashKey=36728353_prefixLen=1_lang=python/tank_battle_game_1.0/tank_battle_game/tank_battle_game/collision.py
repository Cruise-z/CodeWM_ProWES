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
        """
        Initialize the collision detector.
        
        Sets up the collision detection system with default parameters.
        """
        pass

    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """
        Detect collision between tank and projectile.
        
        Args:
            tank: The tank object to check for collision.
            projectile: The projectile object to check for collision.
            
        Returns:
            bool: True if collision is detected, False otherwise.
        """
        # Simple distance-based collision detection
        tank_x, tank_y = tank._position
        proj_x, proj_y = projectile._position
        
        # Calculate distance between tank and projectile
        distance_squared = (tank_x - proj_x) ** 2 + (tank_y - proj_y) ** 2
        
        # Define collision threshold (radius sum)
        collision_threshold_squared = 1.0  # Assuming both have radius of 0.5
        
        return distance_squared <= collision_threshold_squared