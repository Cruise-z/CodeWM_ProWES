"""
Collision detection module for the tank battle game.

This module implements the collision detection logic between game objects.
"""

from typing import Tuple, List


class Collision:
    """Handles collision detection between game objects."""

    def detect(self, tank_position: Tuple[float, float], 
               projectile_position: Tuple[float, float],
               projectile_velocity: Tuple[float, float]) -> bool:
        """
        Detect collision between tank and projectile.
        
        Args:
            tank_position: Position of the tank as (x, y) tuple.
            projectile_position: Position of the projectile as (x, y) tuple.
            projectile_velocity: Velocity of the projectile as (vx, vy) tuple.
            
        Returns:
            bool: True if collision is detected, False otherwise.
        """
        # Simple distance-based collision detection
        tank_x, tank_y = tank_position
        proj_x, proj_y = projectile_position
        
        # Calculate distance between tank and projectile
        distance_squared = (tank_x - proj_x) ** 2 + (tank_y - proj_y) ** 2
        
        # Assume collision radius of 1.0 for simplicity
        collision_radius_squared = 1.0 ** 2
        
        return distance_squared <= collision_radius_squared