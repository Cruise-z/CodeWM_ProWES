"""Collision detection module for the tank battle game."""

from typing import Tuple, List
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game entities."""

    def __init__(self) -> None:
        """Initialize the collision detection system."""
        pass

    def detect(
        self, 
        tank_position: Tuple[float, float], 
        projectile_position: Tuple[float, float]
    ) -> bool:
        """Detect if a collision occurs between the tank and projectile.

        Args:
            tank_position: The current position of the tank as (x, y) coordinates.
            projectile_position: The current position of the projectile as (x, y) coordinates.

        Returns:
            True if a collision is detected, False otherwise.
        """
        # Simple distance-based collision detection
        # Calculate the distance between tank and projectile
        dx = tank_position[0] - projectile_position[0]
        dy = tank_position[1] - projectile_position[1]
        distance_squared = dx * dx + dy * dy
        
        # Define a collision radius (in pixels)
        collision_radius = 10.0
        
        # If the squared distance is less than or equal to the squared collision radius,
        # then a collision has occurred
        return distance_squared <= collision_radius * collision_radius