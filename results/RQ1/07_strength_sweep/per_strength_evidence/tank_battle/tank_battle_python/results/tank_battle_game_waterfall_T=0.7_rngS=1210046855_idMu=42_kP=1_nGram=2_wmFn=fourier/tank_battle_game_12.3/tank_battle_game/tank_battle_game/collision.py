"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles collision
detection logic between game objects like tanks and projectiles.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """
    Handles collision detection between game objects.
    
    This class provides methods to detect when two game objects
    collide with each other.
    """
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up default parameters for collision detection.
        """
        self.collision_distance = 5.0
    
    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """
        Detect if a projectile has collided with a tank.
        
        Args:
            tank: The tank to check for collision
            projectile: The projectile to check for collision
            
        Returns:
            True if collision detected, False otherwise
        """
        # Calculate distance between tank and projectile
        dx = tank.x - projectile.x
        dy = tank.y - projectile.y
        distance_squared = dx * dx + dy * dy
        
        # Compare with collision distance squared (avoid sqrt calculation)
        return distance_squared <= self.collision_distance * self.collision_distance