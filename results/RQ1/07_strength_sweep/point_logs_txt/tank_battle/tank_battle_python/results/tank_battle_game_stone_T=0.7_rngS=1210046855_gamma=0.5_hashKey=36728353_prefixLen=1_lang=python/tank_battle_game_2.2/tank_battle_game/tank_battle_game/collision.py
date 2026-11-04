"""
Collision detection module for the tank battle game.

This module implements the collision checking logic between game entities.
"""

from typing import Tuple, List, Optional


class Collision:
    """Handles collision detection between game entities."""

    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up internal state for tracking collision-related data.
        """
        pass

    def detect(self, 
               tank_position: Tuple[float, float], 
               projectile_position: Tuple[float, float],
               tank_radius: float = 1.0,
               projectile_radius: float = 0.5) -> bool:
        """
        Detect if a collision occurs between tank and projectile.

        Args:
            tank_position: Tuple of (x, y) coordinates for the tank
            projectile_position: Tuple of (x, y) coordinates for the projectile
            tank_radius: Radius of the tank for collision detection (default: 1.0)
            projectile_radius: Radius of the projectile for collision detection (default: 0.5)

        Returns:
            True if collision detected, False otherwise
        """
        tank_x, tank_y = tank_position
        proj_x, proj_y = projectile_position
        
        # Calculate squared distance between tank and projectile to avoid sqrt
        dx = tank_x - proj_x
        dy = tank_y - proj_y
        distance_squared = dx * dx + dy * dy
        
        # Collision occurs if distance is less than sum of radii
        radii_sum = tank_radius + projectile_radius
        return distance_squared <= radii_sum * radii_sum

    def detect_multiple(self, 
                       tank_positions: List[Tuple[float, float]], 
                       projectile_positions: List[Tuple[float, float]],
                       tank_radius: float = 1.0,
                       projectile_radius: float = 0.5) -> List[bool]:
        """
        Detect collisions between multiple tanks and projectiles.

        Args:
            tank_positions: List of tuples containing (x, y) coordinates for tanks
            projectile_positions: List of tuples containing (x, y) coordinates for projectiles
            tank_radius: Radius of the tank for collision detection (default: 1.0)
            projectile_radius: Radius of the projectile for collision detection (default: 0.5)

        Returns:
            List of boolean values indicating collision status for each tank-projectile pair
        """
        results = []
        for tank_pos in tank_positions:
            for proj_pos in projectile_positions:
                collision = self.detect(tank_pos, proj_pos, tank_radius, projectile_radius)
                results.append(collision)
        return results