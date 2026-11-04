"""
Collision detection module for the tank battle game.

This module implements collision detection logic between game entities.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game entities."""
    
    def __init__(self, collision_threshold: float = 10.0) -> None:
        """
        Initialize the collision detector with a threshold.
        
        Args:
            collision_threshold (float): Distance threshold for collision detection.
        """
        self.collision_threshold: float = collision_threshold
    
    def detect(self, tank: Tank, projectile: Optional[Projectile]) -> bool:
        """
        Detect collision between tank and projectile.
        
        Args:
            tank (Tank): The tank entity.
            projectile (Optional[Projectile]): The projectile entity.
            
        Returns:
            bool: True if collision detected, False otherwise.
        """
        if not projectile or not projectile.is_active():
            return False
        
        # Calculate distance between tank and projectile
        dx: float = tank.x - projectile.x
        dy: float = tank.y - projectile.y
        distance_squared: float = dx * dx + dy * dy
        
        # Compare with squared threshold to avoid sqrt calculation
        return distance_squared <= self.collision_threshold * self.collision_threshold