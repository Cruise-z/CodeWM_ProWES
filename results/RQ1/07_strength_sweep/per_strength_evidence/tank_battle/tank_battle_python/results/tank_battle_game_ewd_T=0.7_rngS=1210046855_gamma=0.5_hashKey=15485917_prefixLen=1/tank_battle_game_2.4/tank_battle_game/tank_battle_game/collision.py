"""
Collision detection module for the tank battle game.

This module implements the collision detection logic between game objects.
"""

from typing import Tuple, Optional


class Collision:
    """Handles collision detection between game objects."""
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up default parameters for collision detection.
        """
        self._collision_distance: float = 1.0
    
    def detect(self, tank_position: Tuple[float, float], 
               projectile_position: Tuple[float, float]) -> Optional[bool]:
        """
        Detect collision between tank and projectile.
        
        Args:
            tank_position: The (x, y) coordinates of the tank.
            projectile_position: The (x, y) coordinates of the projectile.
            
        Returns:
            True if collision occurs, False if no collision, None if invalid input.
        """
        # Check for valid positions
        if tank_position is None or projectile_position is None:
            return None
            
        # Calculate distance between tank and projectile
        dx = tank_position[0] - projectile_position[0]
        dy = tank_position[1] - projectile_position[1]
        distance_squared = dx * dx + dy * dy
        
        # Check if distance is less than collision threshold
        return distance_squared <= self._collision_distance * self._collision_distance