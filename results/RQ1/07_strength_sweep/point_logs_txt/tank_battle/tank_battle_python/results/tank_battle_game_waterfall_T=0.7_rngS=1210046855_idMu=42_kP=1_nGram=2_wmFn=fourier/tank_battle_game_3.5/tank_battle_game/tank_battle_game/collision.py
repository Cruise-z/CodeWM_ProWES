"""
Collision detection module for the tank battle game.

This module implements collision detection logic between game objects
such as tanks and projectiles.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """
    Handles collision detection between game objects.
    
    This class provides methods to detect when two game objects collide
    and respond appropriately to those collisions.
    """
    
    def __init__(self) -> None:
        """Initialize the collision detector with default settings."""
        self.collision_distance_threshold: float = 10.0
    
    def detect(self, tank: Tank, projectile: Optional[Projectile]) -> bool:
        """
        Detect collision between a tank and a projectile.
        
        Args:
            tank (Tank): The tank object to check collision with.
            projectile (Optional[Projectile]): The projectile object to check collision with.
            
        Returns:
            bool: True if collision is detected, False otherwise.
        """
        if projectile is None:
            return False
        
        # Calculate distance between tank and projectile
        dx = tank.x - projectile.x
        dy = tank.y - projectile.y
        distance_squared = dx * dx + dy * dy
        
        # Check if distance is less than threshold
        return distance_squared < self.collision_distance_threshold * self.collision_distance_threshold