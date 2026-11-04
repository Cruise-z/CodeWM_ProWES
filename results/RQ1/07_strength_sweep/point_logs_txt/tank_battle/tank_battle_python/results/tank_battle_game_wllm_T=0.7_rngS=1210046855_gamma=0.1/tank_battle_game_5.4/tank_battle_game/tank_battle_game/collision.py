"""
Collision detection module for the tank battle game.

This module implements the collision detection logic between game entities.
"""

from typing import Tuple
from tank_battle_game.projectile import Projectile
from tank_battle_game.tank import Tank


class Collision:
    """Handles collision detection between game entities."""
    
    def __init__(self) -> None:
        """Initialize the collision detector with default settings."""
        self._collision_threshold: float = 5.0
    
    def detect(self, projectile: Projectile, tank: Tank) -> bool:
        """
        Detect if a projectile has collided with a tank.
        
        Args:
            projectile (Projectile): The projectile to check for collision.
            tank (Tank): The tank to check for collision.
            
        Returns:
            bool: True if collision detected, False otherwise.
        """
        # Get positions of both entities
        proj_x, proj_y = projectile.get_position()
        tank_x, tank_y = tank.get_position()
        
        # Calculate distance between projectile and tank
        dx = proj_x - tank_x
        dy = proj_y - tank_y
        distance_squared = dx * dx + dy * dy
        
        # Compare with squared threshold to avoid expensive sqrt calculation
        return distance_squared <= self._collision_threshold * self._collision_threshold