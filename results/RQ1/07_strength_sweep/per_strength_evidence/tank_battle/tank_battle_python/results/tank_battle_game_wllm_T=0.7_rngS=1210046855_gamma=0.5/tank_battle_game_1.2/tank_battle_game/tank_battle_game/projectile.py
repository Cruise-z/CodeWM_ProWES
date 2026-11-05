"""
Projectile movement and interaction module for the tank battle game.

This module implements the projectile entity with movement and interaction capabilities.
"""

from typing import Tuple


class Projectile:
    """Represents a projectile in the battle game."""

    def __init__(
        self, 
        position: Tuple[float, float] = (0.0, 0.0), 
        velocity: Tuple[float, float] = (0.0, 0.0)
    ) -> None:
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
        Move the projectile based on its current velocity.
        
        This method updates the projectile's position according to its velocity.
        """
        # Update position based on velocity
        self._position = (
            self._position[0] + self._velocity[0],
            self._position[1] + self._velocity[1]
        )

    def interact(self) -> None:
        """
        Handle interactions with the environment.
        
        This method would typically handle collisions with walls, obstacles,
        or other game elements.
        """
        # In a real implementation, this would check for collisions
        # with boundaries or other objects and respond accordingly
        pass

    @property
    def position(self) -> Tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            The projectile's position as (x, y) tuple.
        """
        return self._position

    @property
    def velocity(self) -> Tuple[float, float]:
        """
        Get the current velocity of the projectile.
        
        Returns:
            The projectile's velocity as (vx, vy) tuple.
        """
        return self._velocity

    @velocity.setter
    def velocity(self, value: Tuple[float, float]) -> None:
        """
        Set the velocity of the projectile.
        
        Args:
            value: New velocity as (vx, vy) tuple.
        """
        self._velocity = value