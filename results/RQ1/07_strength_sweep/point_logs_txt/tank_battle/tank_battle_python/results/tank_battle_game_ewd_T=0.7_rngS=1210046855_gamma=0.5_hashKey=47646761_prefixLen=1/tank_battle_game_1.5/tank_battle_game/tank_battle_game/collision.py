"""
Collision detection module for the tank battle game.

This module implements the collision checking logic between game entities.
"""

from typing import Tuple, List
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """
    Collision detection class for the tank battle game.
    
    This class handles all collision detection logic between different game entities.
    """

    def __init__(self) -> None:
        """Initialize the collision detector."""
        pass

    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """
        Detect collision between tank and projectile.
        
        Args:
            tank: The tank entity to check collision with
            projectile: The projectile entity to check collision with
            
        Returns:
            True if collision is detected, False otherwise
        """
        # Simple distance-based collision detection
        # Calculate distance between tank and projectile
        tank_x, tank_y = tank.get_position()
        proj_x, proj_y = projectile.get_position()
        
        # Calculate squared distance to avoid sqrt computation
        dx = tank_x - proj_x
        dy = tank_y - proj_y
        distance_squared = dx * dx + dy * dy
        
        # Assume tank radius is 20 and projectile radius is 5
        # Collision occurs if distance is less than sum of radii
        collision_distance_squared = (20 + 5) ** 2
        
        return distance_squared <= collision_distance_squared