"""
Collision detection module for the tank battle game.

This module implements the collision detection logic between game entities.
"""

from typing import Optional
from tank_battle_game.projectile import Projectile
from tank_battle_game.tank import Tank


class Collision:
    """Handles collision detection between game entities."""
    
    def __init__(self) -> None:
        """Initialize the collision detector with default settings."""
        self.collision_distance: float = 10.0
    
    def detect(self, projectile: Optional[Projectile], tank: Tank) -> bool:
        """Detect if a projectile collides with a tank.
        
        Args:
            projectile: The projectile to check for collision
            tank: The tank to check for collision
            
        Returns:
            bool: True if collision occurs, False otherwise
        """
        # If no projectile exists, no collision can occur
        if projectile is None:
            return False
        
        # Calculate distance between projectile and tank
        dx: float = projectile.x - tank.x
        dy: float = projectile.y - tank.y
        distance_squared: float = dx * dx + dy * dy
        
        # Check if distance is less than collision threshold
        return distance_squared < (self.collision_distance * self.collision_distance)