"""
Projectile movement and interaction module for the tank battle game.

This module implements the projectile entity with movement and interaction capabilities.
"""

from typing import Tuple


class Projectile:
    """Represents a projectile in the battle game with movement and interaction capabilities."""

    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), velocity: Tuple[float, float] = (0.0, 0.0)) -> None:
        """
        Initialize the projectile with a given position and velocity.
        
        Args:
            position: Initial position of the projectile as (x, y) coordinates.
            velocity: Initial velocity of the projectile as (vx, vy) components.
        """
        self._position = position
        self._velocity = velocity
        self._active = True

    def move(self) -> None:
        """
        Move the projectile based on its velocity.
        
        This method updates the projectile's position according to its current velocity.
        """
        if self._active:
            # Update position based on velocity
            x, y = self._position
            vx, vy = self._velocity
            self._position = (x + vx, y + vy)

    def interact(self) -> None:
        """
        Handle interactions of the projectile with the game environment.
        
        This method would typically check for collisions with targets or boundaries
        and respond accordingly (e.g., damage targets, disappear on impact).
        """
        # In a more complex implementation, this might check for collisions
        # and modify game state accordingly
        pass

    @property
    def position(self) -> Tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            The projectile's position as (x, y) coordinates.
        """
        return self._position

    @property
    def velocity(self) -> Tuple[float, float]:
        """
        Get the current velocity of the projectile.
        
        Returns:
            The projectile's velocity as (vx, vy) components.
        """
        return self._velocity

    @property
    def active(self) -> bool:
        """
        Check if the projectile is currently active.
        
        Returns:
            True if the projectile is active, False otherwise.
        """
        return self._active

    @active.setter
    def active(self, value: bool) -> None:
        """
        Set the active status of the projectile.
        
        Args:
            value: New active status (True or False).
        """
        self._active = value