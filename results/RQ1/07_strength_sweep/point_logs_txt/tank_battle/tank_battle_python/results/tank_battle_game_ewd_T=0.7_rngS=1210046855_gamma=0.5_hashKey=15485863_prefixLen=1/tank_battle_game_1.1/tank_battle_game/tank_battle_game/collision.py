"""
Collision detection module for the tank battle game.

This module implements the collision detection logic between game objects.
"""

from typing import Tuple
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game objects."""
    
    def __init__(self, collision_threshold: float = 1.0) -> None:
        """
        Initialize the collision detector.
        
        Args:
            collision_threshold: Distance threshold for detecting collisions
        """
        self._collision_threshold = collision_threshold
    
    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """
        Detect collision between tank and projectile.
        
        Args:
            tank: The tank object to check collision with
            projectile: The projectile object to check collision with
            
        Returns:
            bool: True if collision is detected, False otherwise
        """
        # Get positions of both objects
        tank_position = tank.get_position()
        projectile_position = projectile.get_position()
        
        # Calculate Euclidean distance between tank and projectile
        tank_x, tank_y = tank_position
        proj_x, proj_y = projectile_position
        
        distance_squared = (tank_x - proj_x) ** 2 + (tank_y - proj_y) ** 2
        
        # Compare with threshold squared to avoid sqrt computation
        threshold_squared = self._collision_threshold ** 2
        
        return distance_squared <= threshold_squared
    
    def set_collision_threshold(self, threshold: float) -> None:
        """
        Set the collision detection threshold.
        
        Args:
            threshold: New collision threshold value
        """
        self._collision_threshold = threshold
    
    def get_collision_threshold(self) -> float:
        """
        Get the current collision detection threshold.
        
        Returns:
            float: Current collision threshold value
        """
        return self._collision_threshold