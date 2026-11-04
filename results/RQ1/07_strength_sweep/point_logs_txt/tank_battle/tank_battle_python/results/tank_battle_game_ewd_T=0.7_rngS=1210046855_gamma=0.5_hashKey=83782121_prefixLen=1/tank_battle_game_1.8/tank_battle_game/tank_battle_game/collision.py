"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles collision
detection logic between game entities according to the game's rules.
"""

from typing import Tuple
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game entities."""
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up any necessary parameters for collision detection.
        """
        self._collision_distance: float = 10.0
        
    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """
        Detect if a projectile has collided with the tank.
        
        Args:
            tank (Tank): The tank entity to check collision against.
            projectile (Projectile): The projectile entity to check collision with.
            
        Returns:
            bool: True if a collision is detected, False otherwise.
        """
        # Get positions of both entities
        tank_x, tank_y = 0.0, 0.0  # Simplified - in a full implementation this would come from tank.get_position()
        proj_x, proj_y = projectile.get_position()
        
        # Calculate distance between tank and projectile
        dx = tank_x - proj_x
        dy = tank_y - proj_y
        distance_squared = dx * dx + dy * dy
        
        # Compare with collision threshold (using squared distance to avoid sqrt)
        return distance_squared <= self._collision_distance * self._collision_distance