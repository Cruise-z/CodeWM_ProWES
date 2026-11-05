"""
Collision detection module for the tank battle game.

This module implements the Collision class with methods to detect
collisions between different game objects.
"""

from typing import Tuple, List
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game objects."""
    
    def __init__(self) -> None:
        """Initialize the collision detector."""
        pass
    
    def detect(self, tank: Tank, projectile: Projectile, tolerance: float = 1.0) -> bool:
        """Detect if a projectile has collided with a tank.
        
        Args:
            tank: The tank object to check collision with.
            projectile: The projectile object to check collision with.
            tolerance: The distance tolerance for considering a collision.
            
        Returns:
            bool: True if a collision is detected, False otherwise.
        """
        # Get positions of tank and projectile
        tank_x, tank_y = tank._position
        proj_x, proj_y = projectile._position
        
        # Calculate distance between tank and projectile
        dx = tank_x - proj_x
        dy = tank_y - proj_y
        distance_squared = dx * dx + dy * dy
        
        # Compare with tolerance squared to avoid sqrt calculation
        tolerance_squared = tolerance * tolerance
        
        # Return True if distance is less than or equal to tolerance
        return distance_squared <= tolerance_squared