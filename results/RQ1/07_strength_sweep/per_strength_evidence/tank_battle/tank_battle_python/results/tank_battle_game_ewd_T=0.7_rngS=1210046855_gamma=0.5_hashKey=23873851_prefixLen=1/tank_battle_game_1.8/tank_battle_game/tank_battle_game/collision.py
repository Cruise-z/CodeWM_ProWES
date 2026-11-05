"""
Collision detection module for the tank battle game.

This module implements the collision detection logic between game objects.
"""

from typing import Tuple, List, Optional


class Collision:
    """Handles collision detection between game objects."""

    def detect(self, tank_position: Tuple[float, float], 
               projectile_position: Tuple[float, float],
               tank_size: Tuple[float, float] = (1.0, 1.0),
               projectile_size: Tuple[float, float] = (0.1, 0.1)) -> Optional[bool]:
        """
        Detect collision between tank and projectile.
        
        Args:
            tank_position: Tuple representing the tank's x and y coordinates.
            projectile_position: Tuple representing the projectile's x and y coordinates.
            tank_size: Tuple representing the tank's width and height.
            projectile_size: Tuple representing the projectile's width and height.
            
        Returns:
            bool: True if collision detected, False otherwise. None if invalid input.
        """
        # Validate inputs
        if not all(isinstance(pos, (int, float)) for pos in tank_position + projectile_position):
            return None
            
        if not all(isinstance(size, (int, float)) for size in tank_size + projectile_size):
            return None
            
        # Calculate bounding boxes for both objects
        tank_half_width, tank_half_height = tank_size[0] / 2, tank_size[1] / 2
        projectile_half_width, projectile_half_height = projectile_size[0] / 2, projectile_size[1] / 2
        
        # Get positions
        tank_x, tank_y = tank_position
        projectile_x, projectile_y = projectile_position
        
        # Check for collision using axis-aligned bounding box (AABB) method
        if (abs(tank_x - projectile_x) < (tank_half_width + projectile_half_width) and
            abs(tank_y - projectile_y) < (tank_half_height + projectile_half_height)):
            return True
            
        return False