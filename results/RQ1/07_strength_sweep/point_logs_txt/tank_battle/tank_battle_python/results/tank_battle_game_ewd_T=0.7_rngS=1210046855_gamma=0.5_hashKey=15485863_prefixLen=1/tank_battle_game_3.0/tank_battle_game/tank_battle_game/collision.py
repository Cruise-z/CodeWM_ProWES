"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles collision
detection logic between game objects.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """
    Collision detection system for the tank battle game.
    
    This class provides methods to detect collisions between game objects
    such as tanks and projectiles.
    """
    
    def __init__(self) -> None:
        """
        Initialize the collision detection system.
        
        Sets up default parameters for collision detection.
        """
        # Collision detection parameters
        self._collision_distance: float = 1.0
        
    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """
        Detect collision between a tank and a projectile.
        
        Args:
            tank: The tank object to check collision with
            projectile: The projectile object to check collision with
            
        Returns:
            bool: True if collision is detected, False otherwise
        """
        # Calculate distance between tank and projectile
        tank_x, tank_y = tank.x, tank.y
        proj_x, proj_y = projectile.x, projectile.y
        
        # Simple distance-based collision detection
        dx = tank_x - proj_x
        dy = tank_y - proj_y
        distance_squared = dx * dx + dy * dy
        
        # Compare with collision distance squared to avoid sqrt calculation
        return distance_squared <= self._collision_distance * self._collision_distance
        
    def set_collision_distance(self, distance: float) -> None:
        """
        Set the collision detection distance threshold.
        
        Args:
            distance: New collision distance threshold
        """
        self._collision_distance = distance
        
    def get_collision_distance(self) -> float:
        """
        Get the current collision detection distance threshold.
        
        Returns:
            float: Current collision distance threshold
        """
        return self._collision_distance