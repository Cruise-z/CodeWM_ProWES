"""
Collision detection module for the tank battle game.

This module implements the Collision class with methods to detect
collisions between game objects.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game objects."""
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up any necessary parameters for collision detection.
        """
        self.collision_distance: float = 20.0
        
    def detect(self, tank: Tank, projectile: Optional[Projectile]) -> bool:
        """
        Detect if a projectile collides with the tank.
        
        Args:
            tank (Tank): The tank object to check collision against.
            projectile (Optional[Projectile]): The projectile object to check collision with.
            
        Returns:
            bool: True if collision is detected, False otherwise.
        """
        # If there's no projectile, no collision is possible
        if projectile is None:
            return False
            
        # Get positions of tank and projectile
        tank_x, tank_y = tank.x, tank.y
        proj_x, proj_y = projectile.get_position()
        
        # Calculate distance between tank and projectile
        dx = tank_x - proj_x
        dy = tank_y - proj_y
        distance_squared = dx * dx + dy * dy
        
        # Compare with collision distance squared to avoid sqrt calculation
        return distance_squared <= self.collision_distance * self.collision_distance