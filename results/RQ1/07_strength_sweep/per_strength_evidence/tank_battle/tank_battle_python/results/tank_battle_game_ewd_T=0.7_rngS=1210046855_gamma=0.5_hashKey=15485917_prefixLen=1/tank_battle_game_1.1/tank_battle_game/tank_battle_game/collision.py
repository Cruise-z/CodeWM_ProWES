"""
Collision detection module for the tank battle game.

This module implements the collision checking functionality
as specified in the pure rule requirements.
"""

from typing import Tuple, List
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """
    Handles collision detection between game objects.
    
    This class provides methods to detect collisions between tanks and projectiles.
    """

    def __init__(self) -> None:
        """
        Initialize the collision detector.
        """
        pass

    def detect_tank_projectile_collision(self, tank: Tank, 
                                       projectile: Projectile) -> bool:
        """
        Detect collision between a tank and a projectile.
        
        Args:
            tank: The tank object to check collision with.
            projectile: The projectile object to check collision with.
            
        Returns:
            bool: True if collision occurs, False otherwise.
        """
        # Simple distance-based collision detection
        tank_x, tank_y = tank._position
        proj_x, proj_y = projectile._position
        
        # Calculate Euclidean distance between tank and projectile
        distance_squared = (tank_x - proj_x) ** 2 + (tank_y - proj_y) ** 2
        
        # Assume collision radius of 1.0 for simplicity
        collision_radius_squared = 1.0 ** 2
        
        return distance_squared <= collision_radius_squared

    def detect_projectile_wall_collision(self, projectile: Projectile,
                                       boundaries: Tuple[float, float, float, float]) -> bool:
        """
        Detect collision between a projectile and game boundaries.
        
        Args:
            projectile: The projectile to check collision with boundaries.
            boundaries: Tuple of (left, right, top, bottom) boundaries.
            
        Returns:
            bool: True if collision with boundary occurs, False otherwise.
        """
        proj_x, proj_y = projectile._position
        left, right, top, bottom = boundaries
        
        return (proj_x <= left or proj_x >= right or 
                proj_y <= bottom or proj_y >= top)