"""
Collision detection module for the tank battle game.

This module implements the collision detection logic between game entities.
"""

from typing import Tuple, List
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """
    Handles collision detection between game entities.
    
    This class provides methods to detect when different game objects
    intersect or come into contact with each other.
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
            tank: The tank object to check for collision.
            projectile: The projectile object to check for collision.
            
        Returns:
            bool: True if collision is detected, False otherwise.
        """
        # Simple distance-based collision detection
        # In a real implementation, this would use more sophisticated collision detection
        tank_x, tank_y = tank.position
        proj_x, proj_y = projectile.position
        
        # Calculate distance between tank and projectile
        distance_squared = (tank_x - proj_x) ** 2 + (tank_y - proj_y) ** 2
        
        # Assume tank radius is 1.0 and projectile radius is 0.5 for collision detection
        # This gives a combined radius of 1.5, so we compare against 1.5^2 = 2.25
        collision_distance_squared = 2.25
        
        return distance_squared <= collision_distance_squared