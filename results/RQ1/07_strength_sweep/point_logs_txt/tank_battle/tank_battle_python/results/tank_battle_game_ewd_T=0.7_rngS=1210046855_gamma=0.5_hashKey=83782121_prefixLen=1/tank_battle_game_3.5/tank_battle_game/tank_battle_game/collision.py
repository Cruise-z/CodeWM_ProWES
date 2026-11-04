"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles collision detection
between game objects such as tanks and projectiles.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game objects."""

    def __init__(self) -> None:
        """Initialize the collision detector."""
        pass

    def detect(self, tank: Tank, projectile: Optional[Projectile]) -> bool:
        """
        Detect collision between tank and projectile.
        
        Args:
            tank: The tank object to check collision with
            projectile: The projectile object to check collision with
            
        Returns:
            True if collision is detected, False otherwise
        """
        # If there's no projectile, no collision is possible
        if not projectile:
            return False
            
        # Simple distance-based collision detection
        # Calculate distance between tank and projectile
        dx = tank.x - projectile.x
        dy = tank.y - projectile.y
        distance_squared = dx * dx + dy * dy
        
        # Assume a collision radius of 10 units for simplicity
        collision_radius_squared = 10.0 * 10.0
        
        # Return True if distance is less than or equal to collision radius
        return distance_squared <= collision_radius_squared