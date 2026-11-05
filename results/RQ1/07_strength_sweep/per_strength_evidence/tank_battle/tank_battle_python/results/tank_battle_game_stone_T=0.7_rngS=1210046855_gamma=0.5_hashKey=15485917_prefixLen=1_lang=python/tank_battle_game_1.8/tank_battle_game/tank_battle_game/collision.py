"""
Collision detection module for the tank battle game.

This module implements collision detection logic between game objects.
"""

from typing import Tuple, List
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """
    Handles collision detection between game objects.
    
    This class provides methods to detect collisions between tanks, projectiles,
    and other game elements.
    """
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up any necessary internal state for collision detection.
        """
        pass
    
    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """
        Detect collision between a tank and a projectile.
        
        Args:
            tank: The tank object to check collision with.
            projectile: The projectile object to check collision with.
            
        Returns:
            bool: True if collision is detected, False otherwise.
        """
        # Simple distance-based collision detection
        tank_x, tank_y = tank._position
        proj_x, proj_y = projectile._position
        
        # Calculate squared distance to avoid sqrt computation
        dx = tank_x - proj_x
        dy = tank_y - proj_y
        distance_squared = dx * dx + dy * dy
        
        # Assume tank radius is 1.0 and projectile radius is 0.5
        # Collision occurs when distance is less than sum of radii
        collision_distance_squared = (1.0 + 0.5) ** 2
        
        return distance_squared <= collision_distance_squared