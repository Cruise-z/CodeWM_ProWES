"""
Collision detection module for the tank battle game.

This module implements the collision detection logic between game entities.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game entities."""
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up default parameters for collision detection.
        """
        self.collision_distance = 20.0
    
    def detect(self, tank: Tank, projectile: Optional[Projectile]) -> bool:
        """
        Detect collision between tank and projectile.
        
        Args:
            tank (Tank): The tank entity.
            projectile (Optional[Projectile]): The projectile entity.
            
        Returns:
            bool: True if collision detected, False otherwise.
        """
        # If no projectile, no collision possible
        if not projectile or not projectile.active:
            return False
        
        # Calculate distance between tank and projectile
        dx = tank.x - projectile.x
        dy = tank.y - projectile.y
        distance_squared = dx * dx + dy * dy
        
        # Compare with squared collision distance to avoid sqrt calculation
        return distance_squared <= self.collision_distance * self.collision_distance