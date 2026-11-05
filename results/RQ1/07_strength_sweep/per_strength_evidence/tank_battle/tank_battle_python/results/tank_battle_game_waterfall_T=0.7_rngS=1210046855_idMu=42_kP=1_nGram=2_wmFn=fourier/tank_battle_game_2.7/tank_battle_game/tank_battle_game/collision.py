"""
Collision detection module for the tank battle game.

This module implements the collision detection logic between game objects.
"""

from typing import Optional
from tank_battle_game.projectile import Projectile
from tank_battle_game.tank import Tank


class Collision:
    """Handles collision detection between game objects."""
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up default collision parameters.
        """
        self._collision_distance: float = 1.0
        
    def detect(self, projectile: Optional[Projectile], tank: Tank) -> bool:
        """
        Detect if a projectile has collided with a tank.
        
        Args:
            projectile (Optional[Projectile]): The projectile to check for collision.
            tank (Tank): The tank to check for collision.
            
        Returns:
            bool: True if collision detected, False otherwise.
        """
        # If no projectile, no collision possible
        if projectile is None:
            return False
            
        # Get positions
        proj_x, proj_y = projectile.get_position()
        tank_x, tank_y = tank.get_position()
        
        # Calculate distance between projectile and tank
        dx = proj_x - tank_x
        dy = proj_y - tank_y
        distance_squared = dx * dx + dy * dy
        
        # Check if distance is less than collision threshold
        return distance_squared <= self._collision_distance * self._collision_distance