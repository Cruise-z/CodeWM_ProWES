"""
Collision detection module for the tank battle game.

This module implements the collision checking logic between game entities.
"""

from typing import Tuple
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """
    Collision detection class for the tank battle game.
    
    This class handles detecting collisions between game entities.
    """

    def __init__(self) -> None:
        """
        Initialize the collision detector.
        """
        pass

    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """
        Detect collision between tank and projectile.
        
        Args:
            tank: The tank entity to check collision with.
            projectile: The projectile entity to check collision with.
            
        Returns:
            True if collision is detected, False otherwise.
        """
        # Simple distance-based collision detection
        tank_pos = tank.position
        proj_pos = projectile.position
        
        # Calculate distance between tank and projectile
        dx = tank_pos[0] - proj_pos[0]
        dy = tank_pos[1] - proj_pos[1]
        distance_squared = dx * dx + dy * dy
        
        # Assume collision radius for simplicity
        collision_radius = 10.0
        collision_radius_squared = collision_radius * collision_radius
        
        # Return true if distance is less than or equal to collision radius
        return distance_squared <= collision_radius_squared