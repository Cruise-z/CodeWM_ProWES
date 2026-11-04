"""
Collision detection module for the tank battle game.

This module implements the collision detection logic between game objects.
"""

from typing import Tuple, List, Optional


class Collision:
    """Handles collision detection between game objects."""

    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Currently, no specific initialization is required for the collision detector.
        """
        pass

    def detect(self, tank_position: Tuple[float, float], 
               projectile_position: Tuple[float, float],
               tank_radius: float = 1.0,
               projectile_radius: float = 0.5) -> bool:
        """
        Detect if a collision occurs between tank and projectile.
        
        Args:
            tank_position: Tuple of (x, y) coordinates of the tank
            projectile_position: Tuple of (x, y) coordinates of the projectile
            tank_radius: Radius of the tank (default: 1.0)
            projectile_radius: Radius of the projectile (default: 0.5)
            
        Returns:
            bool: True if collision detected, False otherwise
        """
        tank_x, tank_y = tank_position
        proj_x, proj_y = projectile_position
        
        # Calculate distance between tank and projectile
        dx = tank_x - proj_x
        dy = tank_y - proj_y
        distance_squared = dx * dx + dy * dy
        
        # Collision occurs if distance is less than sum of radii
        radius_sum = tank_radius + projectile_radius
        return distance_squared <= radius_sum * radius_sum

    def detect_multiple(self, 
                       tank_positions: List[Tuple[float, float]],
                       projectile_positions: List[Tuple[float, float]],
                       tank_radius: float = 1.0,
                       projectile_radius: float = 0.5) -> List[bool]:
        """
        Detect collisions between multiple tanks and projectiles.
        
        Args:
            tank_positions: List of tuples containing (x, y) coordinates of tanks
            projectile_positions: List of tuples containing (x, y) coordinates of projectiles
            tank_radius: Radius of each tank (default: 1.0)
            projectile_radius: Radius of each projectile (default: 0.5)
            
        Returns:
            List[bool]: List of boolean values indicating collision for each pair
        """
        collisions = []
        for tank_pos in tank_positions:
            for proj_pos in projectile_positions:
                collisions.append(self.detect(tank_pos, proj_pos, tank_radius, projectile_radius))
        return collisions