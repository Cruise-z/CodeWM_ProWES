"""
Collision detection module for the tank battle game.

This module implements collision checking logic between game entities.
"""

from typing import Optional
from tank_battle_game.projectile import Projectile


class Collision:
    """
    Collision detection class for the tank battle game.
    
    This class provides methods to detect collisions between game entities
    such as projectiles and targets.
    """
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up default parameters for collision detection.
        """
        self._collision_threshold: float = 1.0
    
    def detect(self, projectile: Projectile) -> bool:
        """
        Detect if a projectile has collided with something.
        
        Args:
            projectile (Projectile): The projectile to check for collisions.
            
        Returns:
            bool: True if collision detected, False otherwise.
        """
        # For simplicity, we'll assume collision when projectile goes out of bounds
        # In a more complex implementation, this would check against tanks, walls, etc.
        if not projectile.is_active():
            return True
            
        # Simple boundary check - consider collision if projectile moves too far
        # In a real implementation, this might check against game boundaries or other objects
        return projectile.x < 0 or projectile.x > 100 or projectile.y < 0 or projectile.y > 100