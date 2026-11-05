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

    def detect(self, tank: Tank, projectiles: List[Projectile]) -> bool:
        """
        Detect collisions between tank and projectiles.
        
        Args:
            tank: The tank object to check for collisions.
            projectiles: List of projectile objects to check for collisions.
            
        Returns:
            True if collision is detected, False otherwise.
        """
        tank_position = tank.position
        
        for projectile in projectiles:
            projectile_position = projectile.position
            
            # Calculate distance between tank and projectile
            dx = tank_position[0] - projectile_position[0]
            dy = tank_position[1] - projectile_position[1]
            distance = (dx ** 2 + dy ** 2) ** 0.5
            
            # Check if distance is less than collision threshold
            if distance < self._collision_threshold:
                return True
                
        return False

    def detect_projectile_walls(self, projectile: Projectile, 
                              bounds: Tuple[float, float, float, float]) -> bool:
        """
        Detect if projectile hits the boundaries of the game area.
        
        Args:
            projectile: The projectile to check.
            bounds: Tuple of (left, right, top, bottom) boundaries.
            
        Returns:
            True if projectile hits wall, False otherwise.
        """
        x, y = projectile.position
        left, right, top, bottom = bounds
        
        # Check if projectile is outside the boundaries
        if x < left or x > right or y < top or y > bottom:
            return True
            
        return False