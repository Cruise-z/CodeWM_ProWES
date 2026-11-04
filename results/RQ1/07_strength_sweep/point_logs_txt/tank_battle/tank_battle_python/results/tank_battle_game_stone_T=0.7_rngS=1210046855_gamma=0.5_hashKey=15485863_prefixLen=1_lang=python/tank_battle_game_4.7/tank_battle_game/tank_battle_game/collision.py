"""
Collision detection module for the tank battle game.

This module implements the Collision class with methods to detect
collisions between game objects.
"""

from typing import Tuple
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game objects."""
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up any necessary parameters for collision detection.
        """
        pass
        
    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """
        Detect if a projectile has collided with a tank.
        
        Args:
            tank: The tank object to check collision against
            projectile: The projectile object to check collision with
            
        Returns:
            True if collision is detected, False otherwise
        """
        # Simple distance-based collision detection
        # Calculate the distance between tank and projectile
        dx = tank.x - projectile.x
        dy = tank.y - projectile.y
        distance_squared = dx * dx + dy * dy
        
        # Define collision threshold (simplified as a circle radius)
        collision_radius = 1.0
        
        # Return True if distance is less than or equal to collision radius
        return distance_squared <= collision_radius * collision_radius