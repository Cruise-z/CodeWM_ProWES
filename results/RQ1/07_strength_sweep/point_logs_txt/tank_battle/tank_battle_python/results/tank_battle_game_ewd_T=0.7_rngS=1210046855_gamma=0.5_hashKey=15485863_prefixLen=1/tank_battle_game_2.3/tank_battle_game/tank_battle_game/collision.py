"""
Collision detection module for the tank battle game.

This module implements the collision detection logic between game objects
such as tanks and projectiles.
"""

from typing import Optional, Tuple
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game objects."""
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up default parameters for collision detection.
        """
        # Collision detection threshold (distance within which objects are considered colliding)
        self.collision_threshold = 0.5
    
    def detect(self, tank: Tank, projectile: Projectile) -> Optional[Tuple[float, float]]:
        """
        Detect if a projectile has collided with a tank.
        
        Args:
            tank: The tank object to check collision against
            projectile: The projectile object to check collision with
            
        Returns:
            Tuple[float, float]: The collision point coordinates (x, y) if collision occurs,
                                None otherwise
        """
        # Calculate distance between tank and projectile
        dx = tank.x - projectile.x
        dy = tank.y - projectile.y
        distance_squared = dx * dx + dy * dy
        
        # Check if distance is less than collision threshold
        if distance_squared < self.collision_threshold * self.collision_threshold:
            # Return collision point (middle point between tank and projectile)
            collision_x = (tank.x + projectile.x) / 2.0
            collision_y = (tank.y + projectile.y) / 2.0
            return (collision_x, collision_y)
        
        return None