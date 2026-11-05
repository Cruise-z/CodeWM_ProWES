"""
Collision detection module for the tank battle game.

This module implements the collision detection logic for the game,
checking if different game objects intersect or collide with each other.
"""

from typing import Tuple, List, Optional


class Collision:
    """Handles collision detection between game objects."""

    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up internal state for tracking collision-related information.
        """
        pass

    def detect(self, 
               tank_position: Tuple[float, float], 
               projectile_position: Tuple[float, float],
               tank_radius: float = 1.0,
               projectile_radius: float = 0.5) -> bool:
        """
        Detect if a tank and projectile are colliding.
        
        Args:
            tank_position: Tuple of (x, y) coordinates for the tank
            projectile_position: Tuple of (x, y) coordinates for the projectile
            tank_radius: Radius of the tank for collision detection (default: 1.0)
            projectile_radius: Radius of the projectile for collision detection (default: 0.5)
            
        Returns:
            True if the tank and projectile are colliding, False otherwise
        """
        tank_x, tank_y = tank_position
        proj_x, proj_y = projectile_position
        
        # Calculate the distance between tank and projectile centers
        dx = tank_x - proj_x
        dy = tank_y - proj_y
        distance_squared = dx * dx + dy * dy
        
        # Calculate the sum of radii
        radii_sum = tank_radius + projectile_radius
        
        # Check if the distance is less than or equal to the sum of radii
        return distance_squared <= radii_sum * radii_sum

    def detect_multiple(self, 
                        tank_positions: List[Tuple[float, float]], 
                        projectile_positions: List[Tuple[float, float]],
                        tank_radius: float = 1.0,
                        projectile_radius: float = 0.5) -> List[bool]:
        """
        Detect collisions between multiple tanks and projectiles.
        
        Args:
            tank_positions: List of tuples containing (x, y) positions for tanks
            projectile_positions: List of tuples containing (x, y) positions for projectiles
            tank_radius: Radius of tanks for collision detection (default: 1.0)
            projectile_radius: Radius of projectiles for collision detection (default: 0.5)
            
        Returns:
            List of boolean values indicating whether each tank-projectile pair is colliding
        """
        collisions = []
        for tank_pos in tank_positions:
            for proj_pos in projectile_positions:
                collisions.append(self.detect(tank_pos, proj_pos, tank_radius, projectile_radius))
        return collisions