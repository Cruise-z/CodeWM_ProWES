"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles collision checking
between game objects such as projectiles and tanks.
"""

from typing import Optional
from tank_battle_game.projectile import Projectile
from tank_battle_game.tank import Tank


class Collision:
    """Handles collision detection between game objects."""

    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up default parameters for collision detection.
        """
        self.collision_distance: float = 1.0

    def detect(self, projectile: Optional[Projectile], tank: Tank) -> bool:
        """
        Detect collision between a projectile and a tank.
        
        Args:
            projectile (Optional[Projectile]): The projectile to check collision with.
            tank (Tank): The tank to check collision with.
            
        Returns:
            bool: True if collision occurs, False otherwise.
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