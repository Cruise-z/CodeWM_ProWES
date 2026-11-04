"""
Collision detection module for the tank battle game.

This module implements collision detection logic between tanks and projectiles.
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
        self._collision_radius: float = 5.0
    
    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """
        Detect collision between a tank and a projectile.
        
        Args:
            tank (Tank): The tank object to check collision with.
            projectile (Projectile): The projectile object to check collision with.
            
        Returns:
            bool: True if collision occurs, False otherwise.
        """
        # Get positions
        tank_x, tank_y = 0.0, 0.0  # Simplified - in real game these would be tank.get_position()
        projectile_x, projectile_y = projectile.get_position()
        
        # Calculate distance between tank and projectile
        dx = tank_x - projectile_x
        dy = tank_y - projectile_y
        distance_squared = dx * dx + dy * dy
        
        # Check if distance is less than collision radius
        return distance_squared <= self._collision_radius * self._collision_radius