"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles collision detection
between game entities such as tanks and projectiles.
"""

from typing import Tuple
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game entities."""

    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up default collision parameters.
        """
        # Collision detection radius for simple circle-based detection
        self._collision_radius = 10.0

    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """
        Detect collision between a tank and a projectile.
        
        Args:
            tank: The tank entity to check collision with
            projectile: The projectile entity to check collision with
            
        Returns:
            True if collision is detected, False otherwise
        """
        # Calculate distance between tank and projectile positions
        dx = tank.x - projectile.x
        dy = tank.y - projectile.y
        distance_squared = dx * dx + dy * dy
        
        # Compare with collision radius squared to avoid sqrt calculation
        collision_distance_squared = self._collision_radius * self._collision_radius
        
        # If distance is less than or equal to collision radius, collision occurs
        return distance_squared <= collision_distance_squared

    def set_collision_radius(self, radius: float) -> None:
        """
        Set the collision detection radius.
        
        Args:
            radius: The new collision radius to use for detection
        """
        if radius > 0:
            self._collision_radius = radius
        else:
            raise ValueError("Collision radius must be positive")

    def get_collision_radius(self) -> float:
        """
        Get the current collision detection radius.
        
        Returns:
            The current collision radius
        """
        return self._collision_radius