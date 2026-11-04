"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interaction logic.
"""

from typing import Tuple


class Projectile:
    """Represents a projectile in the battle game."""

    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), velocity: Tuple[float, float] = (0.0, 0.0)) -> None:
        """
        Initialize the projectile with a position and velocity.
        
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
        x, y = self._position
        vx, vy = self._velocity
        self._position = (x + vx, y + vy)

    def interact(self) -> None:
        """
        Handle interaction with the game environment.
        
        This method would typically handle collisions with walls, obstacles,
        or other game elements.
        """
        # In a real implementation, this would check for collisions
        # with boundaries or other objects and respond accordingly
        pass