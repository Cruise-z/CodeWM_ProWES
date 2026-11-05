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
        # Get positions of tank and projectile
        tank_pos = tank.position
        proj_pos = projectile.position
        
        # Calculate distance between tank and projectile
        dx = tank_pos[0] - proj_pos[0]
        dy = tank_pos[1] - proj_pos[1]
        distance_squared = dx * dx + dy * dy
        
        # Compare with squared collision threshold to avoid sqrt calculation
        return distance_squared <= self._collision_threshold * self._collision_threshold

    def detect_wall_collision(self, projectile: Projectile, 
                            boundaries: Tuple[float, float, float, float]) -> bool:
        """
        Detect collision between projectile and game boundaries.
        
        Args:
            projectile: The projectile to check boundary collision with.
            boundaries: Tuple of (left, right, top, bottom) boundaries.
            
        Returns:
            True if projectile hits any boundary, False otherwise.
        """
        x, y = projectile.position
        left, right, top, bottom = boundaries
        
        return (x <= left or x >= right or y <= top or y >= bottom)