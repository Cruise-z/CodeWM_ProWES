"""
Projectile entity module for the tank battle game.

This module implements the projectile movement and interaction logic.
"""

from typing import Tuple


class Projectile:
    """
    Projectile entity class representing a bullet fired from a tank.
    
    This class handles projectile movement and interaction behaviors.
    """

    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), velocity: Tuple[float, float] = (0.0, 0.0)) -> None:
        """
        Initialize the projectile with a given position and velocity.
        
        Args:
            position: Initial position of the projectile as (x, y) tuple.
            velocity: Initial velocity of the projectile as (vx, vy) tuple.
        """
        self._position = position
        self._velocity = velocity
        self._active = True

    def move(self) -> None:
        """
        Move the projectile based on its velocity.
        
        This method updates the projectile's position according to its velocity.
        """
        # Update position based on velocity
        self._position = (
            self._position[0] + self._velocity[0],
            self._position[1] + self._velocity[1]
        )
        print("Projectile moved")

    def interact(self) -> None:
        """
        Handle interactions of the projectile with the environment.
        
        This method implements the projectile's interaction behavior,
        such as hitting targets or boundaries.
        """
        # In a more complex implementation, this would check for collisions
        # with other objects or boundaries and respond accordingly
        print("Projectile interacted with environment")
        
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