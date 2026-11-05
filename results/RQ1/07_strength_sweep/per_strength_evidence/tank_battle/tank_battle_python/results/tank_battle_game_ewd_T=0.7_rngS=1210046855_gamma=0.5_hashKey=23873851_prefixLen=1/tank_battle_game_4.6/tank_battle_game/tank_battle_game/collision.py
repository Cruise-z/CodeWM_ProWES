"""Collision detection module for the tank battle game."""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game entities.
    
    This class implements the logic for detecting when projectiles 
    intersect with tanks or other game objects.
    """

    def __init__(self) -> None:
        """Initialize the collision detector."""
        pass

    def detect(self, tank: Optional[Tank] = None, projectile: Optional[Projectile] = None) -> bool:
        """Detect if a collision occurs between a tank and a projectile.
        
        Args:
            tank: The tank to check for collision. Defaults to None.
            projectile: The projectile to check for collision. Defaults to None.
            
        Returns:
            bool: True if a collision is detected, False otherwise.
        """
        # If either tank or projectile is not provided, we can't detect collision
        if tank is None or projectile is None:
            return False
            
        # Simple distance-based collision detection
        # Calculate the distance between tank and projectile
        dx = tank._x - projectile._x
        dy = tank._y - projectile._y
        distance_squared = dx * dx + dy * dy
        
        # Assume collision radius of 1.0 for both tank and projectile
        # This is a simplified model - in practice this could be more sophisticated
        collision_radius = 1.0
        distance_threshold_squared = collision_radius * collision_radius
        
        # Return true if distance is less than or equal to collision radius
        return distance_squared <= distance_threshold_squared