"""
Collision detection module for the tank battle game.

This module implements the collision detection logic for the tank battle game,
handling interactions between different game objects.
"""

from typing import Tuple, List, Optional


class Collision:
    """Handles collision detection between game objects."""

    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up default parameters for collision detection.
        """
        pass

    def detect(self, 
               tank_position: Tuple[float, float], 
               projectile_position: Tuple[float, float],
               tank_size: Tuple[float, float] = (1.0, 1.0),
               projectile_size: Tuple[float, float] = (0.1, 0.1)) -> bool:
        """
        Detect collision between tank and projectile.
        
        Args:
            tank_position: Tuple representing the tank's center position.
            projectile_position: Tuple representing the projectile's center position.
            tank_size: Tuple representing the tank's width and height.
            projectile_size: Tuple representing the projectile's width and height.
            
        Returns:
            bool: True if collision detected, False otherwise.
        """
        # Calculate half sizes for easier comparison
        tank_half_width, tank_half_height = tank_size[0] / 2, tank_size[1] / 2
        projectile_half_width, projectile_half_height = projectile_size[0] / 2, projectile_size[1] / 2
        
        # Calculate the distance between centers
        dx = abs(tank_position[0] - projectile_position[0])
        dy = abs(tank_position[1] - projectile_position[1])
        
        # Calculate the sum of half sizes
        sum_half_widths = tank_half_width + projectile_half_width
        sum_half_heights = tank_half_height + projectile_half_height
        
        # Check for collision
        return dx <= sum_half_widths and dy <= sum_half_heights