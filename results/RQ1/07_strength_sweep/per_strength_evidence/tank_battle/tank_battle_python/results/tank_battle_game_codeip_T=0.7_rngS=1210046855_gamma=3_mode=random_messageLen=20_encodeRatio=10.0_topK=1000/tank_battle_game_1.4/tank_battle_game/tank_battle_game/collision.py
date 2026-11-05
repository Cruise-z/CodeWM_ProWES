"""
Collision detection module for the tank battle game.

This module implements the collision checking logic
as specified in the game's domain model.
"""

from typing import Tuple, List, Optional


class Collision:
    """Handles collision detection between game objects."""
    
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
            tank_radius: Radius of the tank for collision purposes (default: 1.0)
            projectile_radius: Radius of the projectile for collision purposes (default: 0.5)
            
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
        collision_distance_squared = (tank_radius + projectile_radius) ** 2
        
        # Return True if distance is less than or equal to collision distance
        return distance_squared <= collision_distance_squared