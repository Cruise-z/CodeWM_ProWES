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
            position: The initial position of the projectile as (x, y) tuple.
            velocity: The velocity of the projectile as (vx, vy) tuple.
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
        Interact with the environment.
        
        This method simulates interactions such as hitting obstacles or targets.
        """
        # In a more complex implementation, this would handle collisions
        # with terrain, other objects, or targets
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
        Check if the projectile is active.
        
        Returns:
            True if the projectile is active, False otherwise.
        """
        return self._active