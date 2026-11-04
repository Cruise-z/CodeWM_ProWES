"""
Collision detection module for the tank battle game.

This module implements the collision detection logic between tanks and projectiles.
"""

from typing import Tuple
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game entities."""

    @staticmethod
    def detect(tank: Tank, projectile: Projectile) -> bool:
        """
        Detect if a projectile has collided with the tank.

        Args:
            tank: The tank object to check collision against.
            projectile: The projectile object to check collision with.

        Returns:
            bool: True if collision is detected, False otherwise.
        """
        # Get projectile bounds
        proj_left, proj_top, proj_right, proj_bottom = projectile.get_bounds()
        
        # Get tank position
        tank_x, tank_y = tank.get_position()
        
        # Simple rectangle collision detection
        # Assume tank has a rectangular shape centered at its position
        tank_width = 10.0
        tank_height = 10.0
        tank_left = tank_x - tank_width / 2
        tank_top = tank_y - tank_height / 2
        tank_right = tank_x + tank_width / 2
        tank_bottom = tank_y + tank_height / 2
        
        # Check if bounding boxes overlap
        if (proj_left < tank_right and
            proj_right > tank_left and
            proj_top < tank_bottom and
            proj_bottom > tank_top):
            return True
            
        return False