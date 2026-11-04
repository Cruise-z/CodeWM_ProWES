"""
Collision detection module for the tank battle game.

This module implements the collision checking logic between game entities.
"""

from typing import Optional
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection in the tank battle game."""
    
    def detect(self, projectile: Projectile) -> bool:
        """Detect if a projectile has collided with something.
        
        Args:
            projectile: The projectile to check for collisions
            
        Returns:
            bool: True if collision detected, False otherwise
        """
        # Simple collision logic - in a real game this would be more sophisticated
        # For now, we'll consider a collision if the projectile goes off-screen
        # or hits a predefined boundary
        x, y = projectile.get_position()
        
        # Example collision conditions (these would be more complex in a real game)
        # Here we assume collision if projectile moves beyond certain bounds
        if x > 100.0 or x < 0.0 or y > 100.0 or y < 0.0:
            return True
            
        # In a more complex scenario, we might check against other entities
        # For now, we'll just return False to indicate no collision
        return False