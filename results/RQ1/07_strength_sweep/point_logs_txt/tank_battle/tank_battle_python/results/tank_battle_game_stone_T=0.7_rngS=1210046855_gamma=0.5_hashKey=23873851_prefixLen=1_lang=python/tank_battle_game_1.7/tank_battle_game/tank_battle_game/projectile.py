"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interaction logic.
"""

from typing import Optional, Tuple


class Projectile:
    """Represents a projectile in the battle game."""

    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), velocity: Tuple[float, float] = (0.0, 0.0)) -> None:
        """
        Initialize the projectile with a position and velocity.
        
        Args:
            position: Tuple representing the projectile's x and y coordinates.
            velocity: Tuple representing the projectile's velocity in x and y directions.
        """
        self._position = position
        self._velocity = velocity

    def move(self, distance: float = 1.0) -> None:
        """
        Move the projectile based on its velocity.
        
        Args:
            distance: Multiplier for the movement distance (default: 1.0).
        """
        # Update position based on velocity and distance
        self._position = (
            self._position[0] + self._velocity[0] * distance,
            self._position[1] + self._velocity[1] * distance
        )

    def interact(self) -> Optional[Tuple[float, float]]:
        """
        Handle interactions of the projectile with the environment.
        
        Returns:
            Optional tuple representing the new position after interaction,
            or None if no interaction occurred.
        """
        # In a real implementation, this might handle terrain interaction,
        # destruction of objects, etc.
        # For now, we'll just return the current position
        return self._position