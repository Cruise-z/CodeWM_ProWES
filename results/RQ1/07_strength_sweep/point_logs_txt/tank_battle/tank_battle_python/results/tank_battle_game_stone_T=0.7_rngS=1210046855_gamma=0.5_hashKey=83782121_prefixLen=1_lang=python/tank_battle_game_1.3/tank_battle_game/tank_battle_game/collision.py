"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles
collision detection logic between game objects.
"""

from typing import Tuple, List


class Collision:
    """Handles collision detection between game objects."""
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up default parameters for collision detection.
        """
        self._collision_threshold: float = 1.0
    
    def detect(self, tank_position: Tuple[float, float], 
               projectile_position: Tuple[float, float]) -> bool:
        """
        Detect if a collision occurs between tank and projectile.
        
        Args:
            tank_position: The current position of the tank (x, y).
            projectile_position: The current position of the projectile (x, y).
            
        Returns:
            bool: True if collision is detected, False otherwise.
        """
        # Calculate distance between tank and projectile
        dx = tank_position[0] - projectile_position[0]
        dy = tank_position[1] - projectile_position[1]
        distance_squared = dx * dx + dy * dy
        
        # Compare with threshold squared to avoid sqrt calculation
        return distance_squared <= self._collision_threshold * self._collision_threshold