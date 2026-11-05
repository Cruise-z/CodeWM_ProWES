"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles collision checks
between game entities.
"""

from typing import Optional, Tuple
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """
    Handles collision detection between game entities.
    
    This class provides methods to detect when two game objects collide
    and returns information about the collision.
    """
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up default parameters for collision detection.
        """
        # Default collision radius for simple circle-based collision
        self.collision_radius: float = 10.0
    
    def detect(self, tank: Tank, projectile: Projectile) -> Optional[Tuple[Tank, Projectile]]:
        """
        Detect collision between a tank and a projectile.
        
        Args:
            tank: The tank object to check collision against
            projectile: The projectile object to check collision against
            
        Returns:
            A tuple of (tank, projectile) if collision occurs, None otherwise.
        """
        # Calculate distance between tank and projectile centers
        dx: float = tank.x - projectile.x
        dy: float = tank.y - projectile.y
        distance_squared: float = dx * dx + dy * dy
        
        # Compare with collision radius squared to avoid sqrt calculation
        radius_sum_squared: float = self.collision_radius * self.collision_radius
        
        # If distance is less than or equal to sum of radii, collision detected
        if distance_squared <= radius_sum_squared:
            return (tank, projectile)
        
        return None