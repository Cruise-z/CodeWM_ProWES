"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles collision detection
between game entities such as tanks and projectiles.
"""

from typing import Optional, Tuple


class Collision:
    """Handles collision detection between game entities."""
    
    def detect(self, 
               tank_position: Optional[Tuple[float, float]] = None,
               projectile_position: Optional[Tuple[float, float]] = None,
               tank_size: Tuple[float, float] = (1.0, 1.0),
               projectile_size: Tuple[float, float] = (0.5, 0.5)) -> bool:
        """
        Detect collision between tank and projectile.
        
        Args:
            tank_position: Position of the tank as (x, y) tuple
            projectile_position: Position of the projectile as (x, y) tuple
            tank_size: Size of the tank as (width, height) tuple
            projectile_size: Size of the projectile as (width, height) tuple
            
        Returns:
            bool: True if collision is detected, False otherwise
        """
        # If no positions provided, assume no collision
        if tank_position is None or projectile_position is None:
            return False
            
        tank_x, tank_y = tank_position
        proj_x, proj_y = projectile_position
        tank_width, tank_height = tank_size
        proj_width, proj_height = projectile_size
        
        # Simple axis-aligned bounding box collision detection
        # Check if rectangles overlap
        tank_left = tank_x - tank_width / 2
        tank_right = tank_x + tank_width / 2
        tank_top = tank_y + tank_height / 2
        tank_bottom = tank_y - tank_height / 2
        
        proj_left = proj_x - proj_width / 2
        proj_right = proj_x + proj_width / 2
        proj_top = proj_y + proj_height / 2
        proj_bottom = proj_y - proj_height / 2
        
        # Check for overlap
        if (tank_left < proj_right and
            tank_right > proj_left and
            tank_top > proj_bottom and
            tank_bottom < proj_top):
            return True
            
        return False