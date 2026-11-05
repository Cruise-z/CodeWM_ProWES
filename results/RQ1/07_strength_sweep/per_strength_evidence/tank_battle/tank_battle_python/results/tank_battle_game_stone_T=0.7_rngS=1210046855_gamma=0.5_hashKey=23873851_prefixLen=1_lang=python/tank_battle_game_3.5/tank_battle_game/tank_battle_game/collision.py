"""Collision detection module for the tank battle game."""

from typing import Tuple


class Collision:
    """Handles collision detection between game entities."""

    def __init__(self, collision_threshold: float = 1.0) -> None:
        """Initialize the collision detector.

        Args:
            collision_threshold: The distance threshold for considering a collision.
                                Defaults to 1.0.
        """
        self._collision_threshold = collision_threshold

    def detect(
        self, 
        tank_position: Tuple[float, float], 
        projectile_position: Tuple[float, float]
    ) -> bool:
        """Detect if a collision occurs between tank and projectile.

        Args:
            tank_position: The current position of the tank as (x, y) coordinates.
            projectile_position: The current position of the projectile as (x, y) coordinates.

        Returns:
            True if a collision is detected, False otherwise.
        """
        # Calculate the distance between tank and projectile
        dx = tank_position[0] - projectile_position[0]
        dy = tank_position[1] - projectile_position[1]
        distance_squared = dx * dx + dy * dy
        
        # Compare with threshold squared to avoid expensive sqrt calculation
        return distance_squared <= self._collision_threshold * self._collision_threshold