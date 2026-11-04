"""Collision detection module for the tank battle game."""

from typing import Tuple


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
        
        # Define a collision threshold (distance squared)
        collision_threshold_squared = 1.0
        
        # Return True if distance is less than or equal to threshold
        return distance_squared <= collision_threshold_squared