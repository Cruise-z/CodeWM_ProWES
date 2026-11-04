"""Collision detection module for the tank battle game."""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game entities.
    
    This class implements the logic for detecting when projectiles 
    intersect with tanks or other environmental elements.
    """

    def __init__(self) -> None:
        """Initialize the collision detector."""
        pass

    def detect(self, tank: Optional[Tank] = None, projectile: Optional[Projectile] = None) -> bool:
        """Detect if a collision occurs between the tank and projectile.
        
        Args:
            tank: The tank entity to check for collision. Defaults to None.
            projectile: The projectile entity to check for collision. Defaults to None.
            
        Returns:
            bool: True if a collision is detected, False otherwise.
        """
        # If either tank or projectile is not provided, we can't detect collision
        if tank is None or projectile is None:
            return False
            
        # Simple distance-based collision detection
        # In a more sophisticated implementation, this could use bounding boxes
        # or more advanced collision algorithms
        
        # Calculate the distance between tank and projectile
        dx = tank._x - projectile._x
        dy = tank._y - projectile._y
        distance_squared = dx * dx + dy * dy
        
        # Assume a collision radius of 1.0 for simplicity
        # In a real implementation, this would be configurable
        collision_radius_squared = 1.0 * 1.0
        
        # Return whether the distance is less than or equal to the collision radius
        return distance_squared <= collision_radius_squared