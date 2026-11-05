"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles collision detection
between game objects like tanks and projectiles.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """
    Handles collision detection between game objects.
    
    This class provides methods to detect collisions between tanks and projectiles
    based on their positions and sizes.
    """
    
    def __init__(self) -> None:
        """Initialize the collision detector with default parameters."""
        self.collision_distance: float = 10.0
    
    def detect(self, tank: Tank, projectile: Optional[Projectile]) -> bool:
        """
        Detect collision between a tank and a projectile.
        
        Args:
            tank (Tank): The tank object to check collision with.
            projectile (Optional[Projectile]): The projectile object to check collision with.
            
        Returns:
            bool: True if collision is detected, False otherwise.
        """
        # If there's no projectile, no collision is possible
        if projectile is None:
            return False
        
        # Calculate distance between tank and projectile
        dx: float = tank.x - projectile.x
        dy: float = tank.y - projectile.y
        distance_squared: float = dx * dx + dy * dy
        
        # Check if distance is less than collision threshold
        return distance_squared < (self.collision_distance * self.collision_distance)