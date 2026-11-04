"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles collision detection
between game entities.
"""

from typing import Tuple, List, Optional


class Collision:
    """Handles collision detection between game entities."""

    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up any necessary internal state for collision detection.
        """
        pass

    def detect(self, 
               tank_position: Tuple[float, float], 
               projectile_position: Tuple[float, float],
               tank_radius: float = 1.0,
               projectile_radius: float = 0.5) -> Optional[bool]:
        """
        Detect collision between tank and projectile.
        
        Args:
            tank_position: Tuple of (x, y) coordinates for the tank
            projectile_position: Tuple of (x, y) coordinates for the projectile
            tank_radius: Radius of the tank (default: 1.0)
            projectile_radius: Radius of the projectile (default: 0.5)
            
        Returns:
            True if collision detected, False if no collision, None if invalid input
        """
        # Validate input parameters
        if not isinstance(tank_position, tuple) or len(tank_position) != 2:
            return None
            
        if not isinstance(projectile_position, tuple) or len(projectile_position) != 2:
            return None
            
        # Calculate distance between tank and projectile
        tank_x, tank_y = tank_position
        proj_x, proj_y = projectile_position
        
        # Using Euclidean distance formula
        distance_squared = (tank_x - proj_x) ** 2 + (tank_y - proj_y) ** 2
        radius_sum = tank_radius + projectile_radius
        
        # Check if distance is less than or equal to sum of radii
        if distance_squared <= radius_sum ** 2:
            return True
        else:
            return False