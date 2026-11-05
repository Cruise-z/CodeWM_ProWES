"""
Collision detection module for the tank battle game.

This module implements the Collision class with methods to detect
collisions between game entities.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game entities."""
    
    def detect(self, tank: Tank, projectile: Projectile) -> Optional[bool]:
        """
        Detect collision between tank and projectile.
        
        Args:
            tank: The tank object to check collision with
            projectile: The projectile object to check collision with
            
        Returns:
            bool: True if collision occurs, False otherwise. 
                  Returns None if either entity is not active.
        """
        # Check if both entities are active
        if not tank or not projectile:
            return None
            
        # Simple collision detection: check if projectile is at the same position as tank
        # In a real game, this would be more sophisticated (bounding box, circle intersection, etc.)
        if (abs(tank._x - projectile._x) < 1.0 and 
            abs(tank._y - projectile._y) < 1.0):
            return True
            
        return False