"""
Projectile movement and interaction module for the tank battle game.

This module implements the projectile entity with movement and interaction capabilities.
"""

from typing import Tuple


class Projectile:
    """
    Projectile entity class representing a bullet fired from a tank.
    
    This class encapsulates the behavior of a projectile including movement
    and interaction with the game environment.
    """

    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), 
                 velocity: Tuple[float, float] = (0.0, 0.0)) -> None:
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
        self._active = False

    def move(self) -> None:
        """
        Move the projectile based on its velocity.
        
        Updates the projectile's position by adding its velocity components
        to the current position. This simulates the projectile's movement
        through the game world.
        """
        # Update position based on velocity
        x, y = self._position
        vx, vy = self._velocity
        self._position = (x + vx, y + vy)

    def interact(self) -> None:
        """
        Handle interactions between the projectile and the game environment.
        
        This method would contain logic for checking boundaries, terrain
        interactions, or other environmental effects on the projectile.
        """
        # In a more complex implementation, this might check for boundary
        # collisions, terrain effects, or other environmental interactions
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
            value: True to activate the projectile, False to deactivate.
        """
        self._active = value