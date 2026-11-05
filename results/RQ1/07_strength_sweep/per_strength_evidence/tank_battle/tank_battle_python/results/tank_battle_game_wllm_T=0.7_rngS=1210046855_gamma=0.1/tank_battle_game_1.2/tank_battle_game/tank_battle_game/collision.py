"""
Collision detection module for the tank battle game.

This module implements collision detection logic between game entities.
"""

from typing import Tuple
from tank_battle_game.projectile import Projectile
from tank_battle_game.tank import Tank


class Collision:
    """
    Collision detection class for the tank battle game.
    
    This class handles detecting collisions between projectiles and tanks.
    """

    def __init__(self) -> None:
        """Initialize the collision detector with default settings."""
        self._collision_distance: float = 20.0  # Default collision detection distance

    def detect(self, projectile: Projectile, tank: Tank) -> bool:
        """
        Detect if a projectile collides with a tank.
        
        Args:
            projectile: The projectile to check for collision.
            tank: The tank to check for collision.
            
        Returns:
            bool: True if collision detected, False otherwise.
        """
        # Get positions of both entities
        proj_x, proj_y = projectile.get_position()
        tank_x, tank_y = tank.get_position()
        
        # Calculate distance between projectile and tank
        distance_squared = (proj_x - tank_x) ** 2 + (proj_y - tank_y) ** 2
        
        # Compare with collision distance squared (avoiding sqrt calculation)
        return distance_squared <= self._collision_distance ** 2

    def set_collision_distance(self, distance: float) -> None:
        """
        Set the collision detection distance.
        
        Args:
            distance: The new collision distance to use.
        """
        self._collision_distance = distance

    def get_collision_distance(self) -> float:
        """
        Get the current collision detection distance.
        
        Returns:
            float: The current collision distance.
        """
        return self._collision_distance