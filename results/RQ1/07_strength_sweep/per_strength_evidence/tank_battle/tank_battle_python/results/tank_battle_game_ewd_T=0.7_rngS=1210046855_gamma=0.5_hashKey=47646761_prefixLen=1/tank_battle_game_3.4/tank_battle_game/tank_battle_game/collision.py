"""
Collision detection module for the tank battle game.

This module implements the collision detection logic for game objects.
"""

from typing import Tuple
from tank_battle_game.projectile import Projectile
from tank_battle_game.tank import Tank


class Collision:
    """
    Collision detection class for the tank battle game.
    
    This class provides methods to detect collisions between game objects
    such as projectiles and tanks.
    """

    def __init__(self, collision_threshold: float = 1.0) -> None:
        """
        Initialize the collision detector with optional threshold.
        
        Args:
            collision_threshold: Distance threshold for collision detection (default: 1.0)
        """
        self._collision_threshold: float = collision_threshold

    def detect(self, projectile: Projectile, tank: Tank) -> bool:
        """
        Detect if a projectile collides with a tank.
        
        Args:
            projectile: The projectile to check for collision
            tank: The tank to check for collision
            
        Returns:
            True if collision detected, False otherwise
        """
        # Get positions of both objects
        proj_x, proj_y = projectile.get_position()
        tank_x, tank_y = tank.get_position()
        
        # Calculate distance between projectile and tank
        distance_squared = (proj_x - tank_x) ** 2 + (proj_y - tank_y) ** 2
        
        # Compare with threshold squared to avoid sqrt calculation
        return distance_squared <= self._collision_threshold ** 2