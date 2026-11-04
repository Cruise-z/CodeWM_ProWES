"""
Collision detection module for the tank battle game.

This module implements the collision detection logic between game objects.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game objects."""
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up default collision parameters.
        """
        self.collision_distance: float = 1.0
    
    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """
        Detect collision between a tank and a projectile.
        
        Args:
            tank: The tank object to check collision with
            projectile: The projectile object to check collision with
            
        Returns:
            True if collision is detected, False otherwise
        """
        # Calculate distance between tank and projectile
        dx: float = tank.x - projectile.x
        dy: float = tank.y - projectile.y
        distance_squared: float = dx * dx + dy * dy
        
        # Compare with squared collision distance to avoid sqrt calculation
        return distance_squared <= self.collision_distance * self.collision_distance