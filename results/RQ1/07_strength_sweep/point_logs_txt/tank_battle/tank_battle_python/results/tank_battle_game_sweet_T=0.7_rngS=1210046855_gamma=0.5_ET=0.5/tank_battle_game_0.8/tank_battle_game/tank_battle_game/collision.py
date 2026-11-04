"""
Collision detection module for the tank battle game.

This module implements the collision detection logic between game objects.
"""

from typing import Tuple, List
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game objects."""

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
        distance = (dx ** 2 + dy ** 2) ** 0.5
        
        # Check if distance is less than collision threshold
        return distance < self._collision_threshold

    def detect_wall_collision(self, projectile: Projectile, 
                            boundaries: Tuple[float, float, float, float]) -> bool:
        """
        Detect collision between projectile and game boundaries.
        
        Args:
            projectile: The projectile to check collision with boundaries.
            boundaries: Tuple of (left, right, top, bottom) boundaries.
            
        Returns:
            True if collision with boundary is detected, False otherwise.
        """
        x, y = projectile.position
        left, right, top, bottom = boundaries
        
        # Check if projectile is outside boundaries
        return (x <= left or x >= right or y <= top or y >= bottom)