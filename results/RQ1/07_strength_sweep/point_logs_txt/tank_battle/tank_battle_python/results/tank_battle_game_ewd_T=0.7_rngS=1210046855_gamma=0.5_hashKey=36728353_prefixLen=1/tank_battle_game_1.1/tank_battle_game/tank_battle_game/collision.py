"""
Collision detection module for the tank battle game.

This module implements collision checking logic between game entities.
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
        self._collision_threshold = 1.0
    
    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """
        Detect collision between a tank and a projectile.
        
        Args:
            tank: The tank entity to check collision with.
            projectile: The projectile entity to check collision with.
            
        Returns:
            True if a collision is detected, False otherwise.
        """
        tank_x, tank_y = tank.position
        proj_x, proj_y = projectile.position
        
        # Calculate distance between tank and projectile
        dx = tank_x - proj_x
        dy = tank_y - proj_y
        distance_squared = dx * dx + dy * dy
        
        # Compare with threshold squared to avoid sqrt calculation
        return distance_squared <= self._collision_threshold * self._collision_threshold