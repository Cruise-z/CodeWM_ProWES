"""
Collision detection module for the tank battle game.

This module implements the collision detection logic between game entities.
"""

from typing import Tuple, List, Optional


class Collision:
    """Handles collision detection between game entities."""

    def detect(self, tank_position: Tuple[float, float], 
               projectile_position: Tuple[float, float],
               tank_size: Tuple[float, float] = (1.0, 1.0),
               projectile_size: Tuple[float, float] = (0.1, 0.1)) -> bool:
        """
        Detect collision between tank and projectile.
        
        Args:
            tank_position: Tuple representing the tank's center position.
            projectile_position: Tuple representing the projectile's position.
            tank_size: Tuple representing the tank's width and height.
            projectile_size: Tuple representing the projectile's width and height.
            
        Returns:
            bool: True if collision detected, False otherwise.
        """
        # Calculate tank boundaries
        tank_left = tank_position[0] - tank_size[0] / 2
        tank_right = tank_position[0] + tank_size[0] / 2
        tank_top = tank_position[1] - tank_size[1] / 2
        tank_bottom = tank_position[1] + tank_size[1] / 2
        
        # Calculate projectile boundaries
        proj_left = projectile_position[0] - projectile_size[0] / 2
        proj_right = projectile_position[0] + projectile_size[0] / 2
        proj_top = projectile_position[1] - projectile_size[1] / 2
        proj_bottom = projectile_position[1] + projectile_size[1] / 2
        
        # Check for intersection
        if (tank_left < proj_right and
            tank_right > proj_left and
            tank_top < proj_bottom and
            tank_bottom > proj_top):
            return True
            
        return False