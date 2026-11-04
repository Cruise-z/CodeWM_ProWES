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
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up any necessary internal state for collision detection.
        """
        pass
    
    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """
        Detect collision between tank and projectile.
        
        Args:
            tank: The tank object to check collision against
            projectile: The projectile object to check collision against
            
        Returns:
            bool: True if collision occurs, False otherwise
        """
        # Simple collision detection based on position proximity
        # In a real implementation, this would be more sophisticated
        # For now, we'll consider a collision if projectile and tank are at the same position
        return (abs(tank._x - projectile._x) < 0.1 and 
                abs(tank._y - projectile._y) < 0.1)