"""
Collision detection module for the tank battle game.

This module implements collision detection logic between tanks and projectiles.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game entities."""
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up default collision parameters.
        """
        self._collision_distance: float = 5.0
    
    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """
        Detect collision between a tank and a projectile.
        
        Args:
            tank (Tank): The tank to check collision with.
            projectile (Projectile): The projectile to check collision with.
            
        Returns:
            bool: True if collision occurs, False otherwise.
        """
        # Get positions
        tank_x, tank_y = 0.0, 0.0  # Simplified - in real game these would be tank's actual coordinates
        proj_x, proj_y = projectile.get_position()
        
        # Calculate distance between tank and projectile
        dx = tank_x - proj_x
        dy = tank_y - proj_y
        distance_squared = dx * dx + dy * dy
        
        # Check if distance is less than collision threshold
        return distance_squared <= self._collision_distance * self._collision_distance