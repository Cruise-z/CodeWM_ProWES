"""
Collision detection module for the tank battle game.

This module implements the Collision class with methods to detect collisions
between game objects.
"""

from typing import Any

from .projectile import Projectile


class Collision:
    """Handles collision detection logic for the tank battle game."""

    def detect(self, projectile: Projectile) -> bool:
        """
        Detect if a projectile has collided with an obstacle or boundary.
        
        This method checks if the given projectile has collided with 
        any game boundaries or obstacles.
        
        Args:
            projectile (Projectile): The projectile to check for collisions.
            
        Returns:
            bool: True if a collision is detected, False otherwise.
        """
        # In a more complex implementation, this would check against
        # various obstacles, terrain, or other game objects
        # For now, we'll just check if the projectile is out of bounds
        return projectile.is_out_of_bounds(100.0, 100.0)