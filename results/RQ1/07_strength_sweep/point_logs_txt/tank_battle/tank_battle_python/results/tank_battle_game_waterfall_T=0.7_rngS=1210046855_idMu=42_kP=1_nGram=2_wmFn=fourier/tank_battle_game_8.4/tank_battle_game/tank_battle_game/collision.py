"""
Collision detection module for the tank battle game.

This module implements collision checking logic between game entities.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game entities."""
    
    def __init__(self) -> None:
        """Initialize the collision detector."""
        pass
    
    def detect(self, tank: Tank, projectile: Optional[Projectile]) -> bool:
        """
        Detect collision between tank and projectile.
        
        Args:
            tank (Tank): The tank entity.
            projectile (Optional[Projectile]): The projectile entity.
            
        Returns:
            bool: True if collision detected, False otherwise.
        """
        # Check if there is a projectile to check against
        if projectile is None:
            return False
            
        # Simple distance-based collision detection
        # Calculate distance between tank and projectile
        dx = tank.x - projectile.x
        dy = tank.y - projectile.y
        distance_squared = dx * dx + dy * dy
        
        # Define collision radius threshold
        collision_radius = 1.0
        
        # Return True if distance is less than collision radius
        return distance_squared < (collision_radius * collision_radius)