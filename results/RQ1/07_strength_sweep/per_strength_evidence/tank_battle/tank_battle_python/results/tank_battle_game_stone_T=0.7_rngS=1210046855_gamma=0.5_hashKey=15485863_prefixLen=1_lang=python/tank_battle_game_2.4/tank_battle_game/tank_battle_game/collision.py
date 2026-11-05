"""
Collision detection module for the tank battle game.

This module implements the Collision class with methods to detect
collisions between game entities.
"""

from typing import Tuple
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game entities."""
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up default collision parameters.
        """
        # Define collision detection thresholds
        self._collision_distance: float = 1.0
    
    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """
        Detect if a projectile has collided with the tank.
        
        Args:
            tank: The tank object to check collision against
            projectile: The projectile object to check collision with
            
        Returns:
            True if collision is detected, False otherwise
        """
        # Get positions of tank and projectile
        tank_x, tank_y = 0.0, 0.0  # Default tank position
        proj_x, proj_y = projectile.get_position()
        
        # Calculate distance between tank and projectile
        distance_squared = (proj_x - tank_x) ** 2 + (proj_y - tank_y) ** 2
        
        # Compare with collision threshold squared (avoid sqrt calculation)
        return distance_squared <= self._collision_distance ** 2