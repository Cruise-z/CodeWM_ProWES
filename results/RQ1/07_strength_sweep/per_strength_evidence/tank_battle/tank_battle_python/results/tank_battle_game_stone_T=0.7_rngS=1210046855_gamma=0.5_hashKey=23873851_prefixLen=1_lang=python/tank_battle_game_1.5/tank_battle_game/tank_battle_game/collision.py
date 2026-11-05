"""
Collision detection module for the tank battle game.

This module implements the collision detection logic for the tank battle game.
It provides methods to detect when game objects collide with each other.
"""

from typing import Tuple, List, Optional


class Collision:
    """Handles collision detection between game objects."""

    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up internal state for tracking collision detection parameters.
        """
        pass

    def detect(self, 
               tank_position: Tuple[float, float], 
               projectile_position: Tuple[float, float],
               collision_threshold: float = 1.0) -> bool:
        """
        Detect if a collision occurs between tank and projectile.
        
        Args:
            tank_position: Tuple of (x, y) coordinates for the tank
            projectile_position: Tuple of (x, y) coordinates for the projectile
            collision_threshold: Distance threshold for considering a collision
            
        Returns:
            True if collision detected, False otherwise
        """
        tank_x, tank_y = tank_position
        proj_x, proj_y = projectile_position
        
        # Calculate Euclidean distance between tank and projectile
        distance_squared = (tank_x - proj_x) ** 2 + (tank_y - proj_y) ** 2
        distance = distance_squared ** 0.5
        
        # Return whether distance is less than or equal to threshold
        return distance <= collision_threshold