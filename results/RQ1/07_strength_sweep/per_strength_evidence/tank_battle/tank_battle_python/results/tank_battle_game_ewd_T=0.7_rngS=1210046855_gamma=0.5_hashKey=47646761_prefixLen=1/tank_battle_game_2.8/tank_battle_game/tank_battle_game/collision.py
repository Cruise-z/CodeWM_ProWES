"""
Collision detection module for the tank battle game.

This module implements the collision detection logic between game objects.
"""

from typing import Optional
from tank_battle_game.projectile import Projectile


class Collision:
    """
    Collision detection class for the tank battle game.
    
    This class handles detecting collisions between projectiles and other game elements.
    """
    
    def __init__(self) -> None:
        """Initialize the collision detector with default settings."""
        # Default collision radius for projectiles
        self._collision_radius: float = 5.0
    
    def detect(self, projectile: Projectile) -> bool:
        """
        Detect if a projectile has collided with an obstacle or target.
        
        Args:
            projectile: The projectile to check for collisions
            
        Returns:
            bool: True if collision detected, False otherwise
        """
        # For simplicity in this basic implementation,
        # we'll consider a collision if the projectile moves beyond a certain distance
        # In a more complex game, this would check against obstacles, tanks, etc.
        
        # Get projectile position
        x, y = projectile.get_position()
        
        # Simple boundary check - if projectile goes too far, consider it a hit
        # This simulates hitting a wall or target
        max_distance = 100.0
        distance_from_origin = (x**2 + y**2)**0.5
        
        # Return True if projectile has traveled beyond max distance
        # This represents a simple collision condition
        return distance_from_origin >= max_distance