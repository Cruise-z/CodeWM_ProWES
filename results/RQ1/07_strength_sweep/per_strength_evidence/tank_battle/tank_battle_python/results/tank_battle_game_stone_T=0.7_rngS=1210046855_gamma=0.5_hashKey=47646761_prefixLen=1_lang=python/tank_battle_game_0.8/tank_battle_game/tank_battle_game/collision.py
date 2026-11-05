"""
Collision detection module for the tank battle game.

This module implements the logic for detecting collisions between game entities.
"""

from typing import Tuple, List, Optional


class Collision:
    """
    Collision detection class for the tank battle game.
    
    This class provides methods to detect collisions between different game entities
    such as tanks and projectiles.
    """
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up the collision detection system with default parameters.
        """
        pass
    
    def detect(self, tank_x: float, tank_y: float, projectile_x: float, projectile_y: float, 
               tank_radius: float = 1.0, projectile_radius: float = 0.5) -> bool:
        """
        Detect collision between tank and projectile.
        
        Args:
            tank_x (float): X coordinate of the tank.
            tank_y (float): Y coordinate of the tank.
            projectile_x (float): X coordinate of the projectile.
            projectile_y (float): Y coordinate of the projectile.
            tank_radius (float): Radius of the tank for collision detection. Defaults to 1.0.
            projectile_radius (float): Radius of the projectile for collision detection. Defaults to 0.5.
            
        Returns:
            bool: True if collision is detected, False otherwise.
        """
        # Calculate the distance between tank and projectile
        dx = tank_x - projectile_x
        dy = tank_y - projectile_y
        distance_squared = dx * dx + dy * dy
        
        # Calculate the sum of radii
        radii_sum = tank_radius + projectile_radius
        
        # Check if distance is less than or equal to sum of radii
        return distance_squared <= radii_sum * radii_sum
    
    def detect_multiple(self, tank_positions: List[Tuple[float, float]], 
                       projectile_positions: List[Tuple[float, float]], 
                       tank_radius: float = 1.0, projectile_radius: float = 0.5) -> List[bool]:
        """
        Detect collisions between multiple tanks and projectiles.
        
        Args:
            tank_positions (List[Tuple[float, float]]): List of (x, y) positions of tanks.
            projectile_positions (List[Tuple[float, float]]): List of (x, y) positions of projectiles.
            tank_radius (float): Radius of tanks for collision detection. Defaults to 1.0.
            projectile_radius (float): Radius of projectiles for collision detection. Defaults to 0.5.
            
        Returns:
            List[bool]: List of collision results for each tank-projectile pair.
        """
        collisions = []
        for tank_pos in tank_positions:
            for proj_pos in projectile_positions:
                collision = self.detect(tank_pos[0], tank_pos[1], proj_pos[0], proj_pos[1], 
                                      tank_radius, projectile_radius)
                collisions.append(collision)
        return collisions