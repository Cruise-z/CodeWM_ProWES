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
    based on their positions and other relevant factors.
    """
    
    def __init__(self) -> None:
        """Initialize the collision detector with default settings."""
        self.collision_distance_threshold: float = 1.0
    
    def detect(self, tank: Tank, projectile: Optional[Projectile]) -> bool:
        """
        Detect collision between a tank and a projectile.
        
        Args:
            tank (Tank): The tank object to check collision with.
            projectile (Optional[Projectile]): The projectile object to check collision with.
            
        Returns:
            bool: True if collision is detected, False otherwise.
        """
        # If there's no projectile, no collision can occur
        if projectile is None:
            return False
        
        # Calculate distance between tank and projectile
        dx: float = tank.x - projectile.x
        dy: float = tank.y - projectile.y
        distance_squared: float = dx * dx + dy * dy
        
        # Check if distance is less than threshold
        return distance_squared < (self.collision_distance_threshold * self.collision_distance_threshold)