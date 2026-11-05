"""
Collision detection module for the tank battle game.

This module implements the collision detection logic between game objects.
"""

from typing import Tuple
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game objects."""
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up default collision parameters.
        """
        self._collision_distance: float = 10.0
        
    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """
        Detect collision between tank and projectile.
        
        Args:
            tank (Tank): The tank object to check collision with.
            projectile (Projectile): The projectile object to check collision with.
            
        Returns:
            bool: True if collision is detected, False otherwise.
        """
        # Get positions of tank and projectile
        tank_x: float = 0.0  # Simplified - in real game this would come from tank.get_position()
        tank_y: float = 0.0  # Simplified - in real game this would come from tank.get_position()
        proj_x: float = projectile.get_position()[0]
        proj_y: float = projectile.get_position()[1]
        
        # Calculate distance between tank and projectile
        dx: float = tank_x - proj_x
        dy: float = tank_y - proj_y
        distance_squared: float = dx * dx + dy * dy
        
        # Check if distance is less than collision threshold
        return distance_squared <= self._collision_distance * self._collision_distance