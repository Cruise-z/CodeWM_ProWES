"""
Collision detection module for the tank battle game.

This module implements the collision checking logic
as part of the game's pure rules.
"""

from typing import Tuple, List


class Collision:
    """Handles collision detection between game entities."""
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up the collision detection system with default parameters.
        """
        self._collision_threshold = 1.0
    
    def detect(self, tank_position: Tuple[float, float], 
               projectile_position: Tuple[float, float]) -> bool:
        """
        Detect collision between tank and projectile.
        
        Args:
            tank_position: The (x, y) coordinates of the tank's position.
            projectile_position: The (x, y) coordinates of the projectile's position.
            
        Returns:
            bool: True if collision is detected, False otherwise.
        """
        tank_x, tank_y = tank_position
        proj_x, proj_y = projectile_position
        
        # Calculate Euclidean distance between tank and projectile
        distance_squared = (tank_x - proj_x) ** 2 + (tank_y - proj_y) ** 2
        
        # Compare with squared threshold to avoid expensive sqrt calculation
        return distance_squared <= self._collision_threshold ** 2
    
    def detect_multiple(self, tank_position: Tuple[float, float], 
                        projectile_positions: List[Tuple[float, float]]) -> List[bool]:
        """
        Detect collisions between tank and multiple projectiles.
        
        Args:
            tank_position: The (x, y) coordinates of the tank's position.
            projectile_positions: List of (x, y) coordinates of projectiles.
            
        Returns:
            List[bool]: List of collision results for each projectile.
        """
        return [self.detect(tank_position, proj_pos) 
                for proj_pos in projectile_positions]