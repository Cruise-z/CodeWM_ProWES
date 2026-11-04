"""
Projectile movement and interaction module for the tank battle game.

This module implements the projectile entity with movement and interaction capabilities.
"""

from typing import Tuple


class Projectile:
    """Represents a projectile in the battle game."""

    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), velocity: Tuple[float, float] = (0.0, 0.0)) -> None:
        """
        Initialize the projectile with position and velocity.
        
        Args:
            position: Initial position of the projectile as (x, y) tuple.
            velocity: Initial velocity of the projectile as (vx, vy) tuple.
        """
        self._position = position
        self._velocity = velocity

    def move(self) -> None:
        """
        Move the projectile based on its velocity.
        
        This method updates the projectile's position based on its current velocity.
        """
        # Update position based on velocity
        self._position = (
            self._position[0] + self._velocity[0],
            self._position[1] + self._velocity[1]
        )
        print(f"Projectile moved to position {self._position}")

    def interact(self) -> None:
        """
        Handle interactions of the projectile with the environment.
        
        This method would typically check for collisions with walls or other objects
        and respond accordingly (e.g., bounce, disappear).
        """
        # In a real implementation, this would check for wall collisions
        # and handle them appropriately
        print("Projectile interacted with environment")