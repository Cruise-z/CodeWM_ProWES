"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles collision detection logic
between game entities.
"""

from typing import Tuple, List


class Collision:
    """Handles collision detection between game entities."""

    def detect(self, tank_position: Tuple[float, float], 
               projectile_position: Tuple[float, float],
               tank_size: Tuple[float, float] = (1.0, 1.0),
               projectile_size: Tuple[float, float] = (0.1, 0.1)) -> bool:
        """
        Detect collision between tank and projectile.
        
        Args:
            tank_position: The (x, y) coordinates of the tank's center.
            projectile_position: The (x, y) coordinates of the projectile's center.
            tank_size: The (width, height) dimensions of the tank.
            projectile_size: The (width, height) dimensions of the projectile.
            
        Returns:
            bool: True if collision detected, False otherwise.
        """
        tank_half_width, tank_half_height = tank_size[0] / 2, tank_size[1] / 2
        proj_half_width, proj_half_height = projectile_size[0] / 2, projectile_size[1] / 2
        
        # Calculate boundaries of tank
        tank_left = tank_position[0] - tank_half_width
        tank_right = tank_position[0] + tank_half_width
        tank_top = tank_position[1] - tank_half_height
        tank_bottom = tank_position[1] + tank_half_height
        
        # Calculate boundaries of projectile
        proj_left = projectile_position[0] - proj_half_width
        proj_right = projectile_position[0] + proj_half_width
        proj_top = projectile_position[1] - proj_half_height
        proj_bottom = projectile_position[1] + proj_half_height
        
        # Check for overlap
        if (tank_left < proj_right and
            tank_right > proj_left and
            tank_top < proj_bottom and
            tank_bottom > proj_top):
            return True
            
        return False