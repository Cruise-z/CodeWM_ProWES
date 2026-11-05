"""
Collision detection module for the tank battle game.

This module implements the collision detection logic between game entities.
"""

from typing import Tuple
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game entities."""

    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """
        Detect if a projectile has collided with the tank.

        Args:
            tank: The tank object to check collision against.
            projectile: The projectile object to check collision with.

        Returns:
            bool: True if collision is detected, False otherwise.
        """
        # Get positions of both entities
        tank_x, tank_y = tank.get_position()
        proj_x, proj_y = projectile.get_position()
        
        # Get bounding boxes for both entities
        tank_bounds = self._get_tank_bounds(tank_x, tank_y)
        proj_bounds = projectile.get_bounds()
        
        # Check if bounding boxes intersect
        return self._boxes_intersect(tank_bounds, proj_bounds)

    def _get_tank_bounds(self, x: float, y: float) -> Tuple[float, float, float, float]:
        """
        Get the bounding box for the tank.

        Args:
            x: The x-coordinate of the tank.
            y: The y-coordinate of the tank.

        Returns:
            tuple[float, float, float, float]: The left, top, right, and bottom
            boundaries of the tank's bounding box.
        """
        # Simple rectangular bounds for the tank
        # Assuming tank is 20 units wide and 20 units tall
        left = x - 10.0
        top = y - 10.0
        right = x + 10.0
        bottom = y + 10.0
        
        return (left, top, right, bottom)

    def _boxes_intersect(self, box1: Tuple[float, float, float, float], 
                        box2: Tuple[float, float, float, float]) -> bool:
        """
        Check if two bounding boxes intersect.

        Args:
            box1: The first bounding box as (left, top, right, bottom).
            box2: The second bounding box as (left, top, right, bottom).

        Returns:
            bool: True if boxes intersect, False otherwise.
        """
        left1, top1, right1, bottom1 = box1
        left2, top2, right2, bottom2 = box2
        
        # Check if boxes don't overlap
        if (right1 <= left2 or  # box1 is to the left of box2
            right2 <= left1 or  # box2 is to the left of box1
            bottom1 <= top2 or  # box1 is above box2
            bottom2 <= top1):   # box2 is above box1
            return False
            
        return True