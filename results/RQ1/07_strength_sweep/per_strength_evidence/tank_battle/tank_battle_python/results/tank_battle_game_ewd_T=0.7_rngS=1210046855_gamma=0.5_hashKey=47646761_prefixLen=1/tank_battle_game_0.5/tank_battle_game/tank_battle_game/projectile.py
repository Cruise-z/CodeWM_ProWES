"""
Projectile movement and interaction module for the tank battle game.

This module implements the projectile entity with movement and interaction capabilities.
"""

from typing import Tuple


class Projectile:
    """
    Projectile entity class representing a bullet fired from a tank.
    
    This class encapsulates the behavior of a projectile including movement
    and interaction with game environment.
    """

    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), velocity: Tuple[float, float] = (0.0, 0.0)) -> None:
        """
        Initialize the projectile with a given position and velocity.
        
        Args:
            position: Initial position of the projectile as (x, y) coordinates.
                      Defaults to (0.0, 0.0).
            velocity: Initial velocity of the projectile as (vx, vy) components.
                      Defaults to (0.0, 0.0).
        """
        self._position = position
        self._velocity = velocity

    def move(self) -> None:
        """
        Move the projectile based on its velocity.
        
        Updates the projectile's position by adding its velocity components
        to the current position.
        """
        # Update position based on velocity
        self._position = (
            self._position[0] + self._velocity[0],
            self._position[1] + self._velocity[1]
        )

    def interact(self) -> None:
        """
        Interact with the game environment.
        
        This method handles interactions such as boundary checking or
        environmental effects on the projectile.
        """
        # In a real implementation, this might check for collisions with
        # boundaries or other environmental factors
        pass