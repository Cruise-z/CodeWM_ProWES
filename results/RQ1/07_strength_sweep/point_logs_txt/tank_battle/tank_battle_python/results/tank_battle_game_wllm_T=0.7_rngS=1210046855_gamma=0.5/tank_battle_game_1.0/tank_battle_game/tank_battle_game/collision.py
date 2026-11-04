"""
Collision detection module for the tank battle game.

This module implements the collision detection logic between game entities.
"""

from typing import Tuple, List
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game entities."""

    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up default parameters for collision detection.
        """
        self._collision_threshold = 1.0  # Distance threshold for collision

    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """
        Detect collision between tank and projectile.
        
        Args:
            tank: The tank object to check collision with.
            projectile: The projectile object to check collision with.
            
        Returns:
            True if collision is detected, False otherwise.
        """
        # Calculate distance between tank and projectile
        tank_x, tank_y = tank.position
        proj_x, proj_y = projectile.position
        
        # Simple Euclidean distance calculation
        distance_squared = (tank_x - proj_x) ** 2 + (tank_y - proj_y) ** 2
        distance = distance_squared ** 0.5
        
        # Check if distance is less than collision threshold
        return distance < self._collision_threshold

    def detect_wall_collision(self, projectile: Projectile, 
                            boundaries: Tuple[float, float, float, float]) -> bool:
        """
        Detect collision between projectile and game boundaries.
        
        Args:
            projectile: The projectile to check for boundary collision.
            boundaries: Tuple of (left, right, top, bottom) boundaries.
            
        Returns:
            True if collision with boundaries is detected, False otherwise.
        """
        proj_x, proj_y = projectile.position
        left, right, top, bottom = boundaries
        
        # Check if projectile is outside boundaries
        return (proj_x <= left or proj_x >= right or 
                proj_y <= top or proj_y >= bottom)