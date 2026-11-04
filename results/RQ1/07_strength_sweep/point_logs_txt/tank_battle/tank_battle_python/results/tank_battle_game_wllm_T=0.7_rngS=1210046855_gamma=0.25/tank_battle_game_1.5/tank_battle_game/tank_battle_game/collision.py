"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles collision detection
between game entities.
"""

from typing import Tuple, List, Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game entities."""

    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up the collision detection system with default parameters.
        """
        pass

    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """
        Detect collision between tank and projectile.
        
        Args:
            tank: The tank object to check for collision.
            projectile: The projectile object to check for collision.
            
        Returns:
            True if a collision is detected, False otherwise.
        """
        # Simple distance-based collision detection
        tank_x, tank_y = tank._position
        proj_x, proj_y = projectile._position
        
        # Calculate squared distance to avoid square root computation
        dx = tank_x - proj_x
        dy = tank_y - proj_y
        distance_squared = dx * dx + dy * dy
        
        # Define collision radius (could be configurable)
        collision_radius = 1.0
        
        # Return true if distance is less than or equal to collision radius
        return distance_squared <= collision_radius * collision_radius