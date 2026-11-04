"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles collision detection
between game objects like projectiles and tanks.
"""

from typing import Tuple
from tank_battle_game.projectile import Projectile
from tank_battle_game.tank import Tank


class Collision:
    """Handles collision detection between game objects."""
    
    def __init__(self) -> None:
        """Initialize the collision detector with default settings."""
        self._collision_distance: float = 10.0  # Default distance for collision detection
        
    def detect(self, projectile: Projectile, tank: Tank) -> bool:
        """Detect if a projectile has collided with a tank.
        
        Args:
            projectile (Projectile): The projectile to check for collision.
            tank (Tank): The tank to check for collision.
            
        Returns:
            bool: True if collision detected, False otherwise.
        """
        # Get positions of both objects
        proj_x, proj_y = projectile.get_position()
        tank_x, tank_y = tank.get_position()
        
        # Calculate distance between projectile and tank
        distance_squared = (proj_x - tank_x) ** 2 + (proj_y - tank_y) ** 2
        
        # Compare with collision distance squared (avoiding sqrt calculation)
        return distance_squared <= self._collision_distance ** 2
        
    def set_collision_distance(self, distance: float) -> None:
        """Set the collision detection distance.
        
        Args:
            distance (float): The new collision distance threshold.
        """
        self._collision_distance = distance
        
    def get_collision_distance(self) -> float:
        """Get the current collision detection distance.
        
        Returns:
            float: The current collision distance threshold.
        """
        return self._collision_distance