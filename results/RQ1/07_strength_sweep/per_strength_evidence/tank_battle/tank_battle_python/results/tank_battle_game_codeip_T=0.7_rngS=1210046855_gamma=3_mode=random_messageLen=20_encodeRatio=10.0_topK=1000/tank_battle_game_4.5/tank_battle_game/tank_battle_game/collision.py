"""
Collision detection module for the tank battle game.

This module implements the Collision class with methods to detect
collisions between game objects.
"""

from typing import Tuple
from .projectile import Projectile


class Collision:
    """Handles collision detection logic for the tank battle game."""

    def __init__(self) -> None:
        """Initialize the collision detector with default parameters."""
        # Default collision boundaries
        self._boundary_x_min: float = 0.0
        self._boundary_x_max: float = 100.0
        self._boundary_y_min: float = 0.0
        self._boundary_y_max: float = 100.0

    def detect(self, projectile: Projectile) -> bool:
        """
        Detect if a projectile has collided with game boundaries.
        
        Args:
            projectile (Projectile): The projectile to check for collisions.
            
        Returns:
            bool: True if collision detected, False otherwise.
        """
        # Get projectile position
        x, y = projectile.get_position()
        
        # Check boundary collisions
        if (x < self._boundary_x_min or 
            x > self._boundary_x_max or 
            y < self._boundary_y_min or 
            y > self._boundary_y_max):
            return True
            
        return False