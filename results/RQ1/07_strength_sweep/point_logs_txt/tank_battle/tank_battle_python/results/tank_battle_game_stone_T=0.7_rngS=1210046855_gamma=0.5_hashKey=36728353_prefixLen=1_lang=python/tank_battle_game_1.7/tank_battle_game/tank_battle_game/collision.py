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
        
        Sets up any necessary data structures for tracking collisions.
        """
        pass

    def detect(self, 
               tank_position: Tuple[float, float], 
               projectile_position: Tuple[float, float],
               tank_radius: float = 1.0,
               projectile_radius: float = 0.5) -> bool:
        """
        Detect if a collision occurs between the tank and projectile.

        Args:
            tank_position: Tuple of (x, y) coordinates for the tank
            projectile_position: Tuple of (x, y) coordinates for the projectile
            tank_radius: Radius of the tank (default: 1.0)
            projectile_radius: Radius of the projectile (default: 0.5)

        Returns:
            True if a collision is detected, False otherwise
        """
        tank_x, tank_y = tank_position
        proj_x, proj_y = projectile_position
        
        # Calculate distance between tank and projectile
        dx = tank_x - proj_x
        dy = tank_y - proj_y
        distance_squared = dx * dx + dy * dy
        
        # Calculate sum of radii
        radii_sum = tank_radius + projectile_radius
        
        # Check if distance is less than or equal to sum of radii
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
            tank_radius: Radius of the tanks (default: 1.0)
            projectile_radius: Radius of the projectiles (default: 0.5)

        Returns:
            List of booleans indicating whether each tank-projectile pair collided
        """
        results = []
        for tank_pos in tank_positions:
            for proj_pos in projectile_positions:
                collision = self.detect(tank_pos, proj_pos, tank_radius, projectile_radius)
                results.append(collision)
        return results