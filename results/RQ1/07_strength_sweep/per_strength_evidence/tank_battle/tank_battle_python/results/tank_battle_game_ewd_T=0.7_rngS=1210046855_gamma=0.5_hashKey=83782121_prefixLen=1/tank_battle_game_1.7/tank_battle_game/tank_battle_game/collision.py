"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles collision detection
between game objects like tanks and projectiles.
"""

from typing import Tuple


class Collision:
    """Handles collision detection logic for the tank battle game."""
    
    def __init__(self) -> None:
        """
        Initialize the collision detector with default settings.
        
        Sets up the collision detection system with default parameters
        for detecting collisions between game objects.
        """
        self._collision_threshold = 1.0
    
    def detect(self, tank_pos: Tuple[float, float], 
               projectile_pos: Tuple[float, float]) -> bool:
        """
        Detect collision between tank and projectile.
        
        Args:
            tank_pos (Tuple[float, float]): Current position of the tank (x, y)
            projectile_pos (Tuple[float, float]): Current position of the projectile (x, y)
            
        Returns:
            bool: True if collision is detected, False otherwise
        """
        # Calculate distance between tank and projectile
        tank_x, tank_y = tank_pos
        proj_x, proj_y = projectile_pos
        
        # Simple Euclidean distance calculation
        distance_squared = (tank_x - proj_x) ** 2 + (tank_y - proj_y) ** 2
        
        # Compare with threshold squared to avoid sqrt computation
        return distance_squared <= self._collision_threshold ** 2