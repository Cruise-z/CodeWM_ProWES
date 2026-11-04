"""
Collision detection module for the tank battle game.

This module implements collision detection logic between game entities.
"""

from typing import Tuple
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """
    Collision detection class for the tank battle game.
    
    This class provides methods to detect collisions between different game entities.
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
            tank: The tank entity
            projectile: The projectile entity
            
        Returns:
            True if collision is detected, False otherwise
        """
        # Simple distance-based collision detection
        # In a real implementation, this would use more sophisticated collision algorithms
        if not projectile.is_active():
            return False
            
        # Calculate distance between tank and projectile
        distance_squared = (tank._x - projectile._x) ** 2 + (tank._y - projectile._y) ** 2
        # Use squared distance to avoid expensive square root calculation
        # Assume collision radius of 1.0 for both tank and projectile
        collision_radius_sum = 1.0 + 1.0
        collision_radius_sum_squared = collision_radius_sum ** 2
        
        return distance_squared <= collision_radius_sum_squared