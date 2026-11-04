"""
Collision detection module for the tank battle game.

This module implements the collision detection logic for game objects.
"""

from typing import Tuple, List, Optional


class Collision:
    """
    Collision detection class for handling collision checks between game objects.
    
    This class provides methods to detect collisions between different game entities
    and manage collision responses.
    """
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up the collision detection system with default parameters.
        """
        pass
    
    def detect(self, 
               tank_position: Tuple[float, float], 
               projectile_position: Tuple[float, float],
               tank_radius: float = 1.0,
               projectile_radius: float = 0.5) -> bool:
        """
        Detect collision between tank and projectile.
        
        Args:
            tank_position (Tuple[float, float]): Current position of the tank (x, y).
            projectile_position (Tuple[float, float]): Current position of the projectile (x, y).
            tank_radius (float): Radius of the tank for collision detection. Defaults to 1.0.
            projectile_radius (float): Radius of the projectile for collision detection. Defaults to 0.5.
            
        Returns:
            bool: True if collision detected, False otherwise.
        """
        # Calculate distance between tank and projectile
        tank_x, tank_y = tank_position
        proj_x, proj_y = projectile_position
        
        # Use Euclidean distance to determine if objects are close enough to collide
        distance_squared = (tank_x - proj_x) ** 2 + (tank_y - proj_y) ** 2
        radius_sum = tank_radius + projectile_radius
        
        # Return true if distance is less than or equal to sum of radii
        return distance_squared <= radius_sum ** 2
    
    def detect_multiple(self, 
                       tank_positions: List[Tuple[float, float]], 
                       projectile_positions: List[Tuple[float, float]],
                       tank_radius: float = 1.0,
                       projectile_radius: float = 0.5) -> List[bool]:
        """
        Detect collisions between multiple tanks and multiple projectiles.
        
        Args:
            tank_positions (List[Tuple[float, float]]): List of tank positions [(x, y), ...].
            projectile_positions (List[Tuple[float, float]]): List of projectile positions [(x, y), ...].
            tank_radius (float): Radius of tanks for collision detection. Defaults to 1.0.
            projectile_radius (float): Radius of projectiles for collision detection. Defaults to 0.5.
            
        Returns:
            List[bool]: List of collision results for each tank-projectile pair.
        """
        results = []
        for tank_pos in tank_positions:
            for proj_pos in projectile_positions:
                collision = self.detect(tank_pos, proj_pos, tank_radius, projectile_radius)
                results.append(collision)
        return results