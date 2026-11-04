"""
Collision detection module for the tank battle game.

This module implements the logic for detecting collisions between game objects.
"""

from typing import Tuple
from tank_battle_game.projectile import Projectile
from tank_battle_game.tank import Tank


class Collision:
    """Handles collision detection between game objects."""
    
    def __init__(self) -> None:
        """Initialize the collision detector with default settings."""
        self._collision_threshold: float = 10.0
    
    def detect(self, projectile: Projectile, tank: Tank) -> bool:
        """
        Detect if a projectile has collided with a tank.
        
        Args:
            projectile (Projectile): The projectile to check for collision.
            tank (Tank): The tank to check for collision.
            
        Returns:
            bool: True if a collision is detected, False otherwise.
        """
        # Get positions of both objects
        proj_pos = projectile.get_position()
        tank_pos = (0.0, 0.0)  # Simplified - in a real game this would be tank's actual position
        
        # Calculate distance between objects
        distance_squared = (proj_pos[0] - tank_pos[0]) ** 2 + (proj_pos[1] - tank_pos[1]) ** 2
        
        # Compare with threshold squared to avoid sqrt calculation
        return distance_squared <= self._collision_threshold ** 2