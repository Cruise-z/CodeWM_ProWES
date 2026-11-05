"""
Collision detection module for the tank battle game.

This module implements the collision detection logic between game entities.
"""

from typing import Tuple, List, Any
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """
    Collision detection class for the tank battle game.
    
    This class handles all collision detection logic between game entities.
    """

    def __init__(self) -> None:
        """Initialize the collision detector."""
        pass

    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """
        Detect collision between tank and projectile.
        
        Args:
            tank: The tank object to check collision with
            projectile: The projectile object to check collision with
            
        Returns:
            True if collision is detected, False otherwise
        """
        # Simple distance-based collision detection
        # Calculate distance between tank and projectile
        tank_x, tank_y = tank.position
        proj_x, proj_y = projectile.position
        
        # Calculate squared distance to avoid sqrt computation
        dx = tank_x - proj_x
        dy = tank_y - proj_y
        distance_squared = dx * dx + dy * dy
        
        # Define collision radius (adjustable parameter)
        collision_radius = 15.0  # Units
        
        # Check if distance is less than collision radius
        return distance_squared <= collision_radius * collision_radius