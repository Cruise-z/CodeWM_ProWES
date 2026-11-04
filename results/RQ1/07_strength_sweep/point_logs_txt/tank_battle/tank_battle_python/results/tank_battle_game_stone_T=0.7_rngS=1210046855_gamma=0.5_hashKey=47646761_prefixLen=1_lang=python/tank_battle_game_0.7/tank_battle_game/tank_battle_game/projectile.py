"""
Projectile movement and interaction module for the tank battle game.

This module implements the projectile entity with movement and interaction capabilities.
"""

from typing import Tuple


class Projectile:
    """
    Projectile entity class representing a bullet fired from a tank.
    
    This class encapsulates the behavior of a projectile including movement and
    interaction with game elements.
    """

    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), velocity: Tuple[float, float] = (0.0, 0.0)) -> None:
        """
        Initialize the projectile with a given position and velocity.
        
        Args:
            position: Initial position of the projectile as (x, y) tuple.
                      Defaults to (0.0, 0.0).
            velocity: Initial velocity of the projectile as (vx, vy) tuple.
                      Defaults to (0.0, 0.0).
        """
        self._position = position
        self._velocity = velocity
        self._active = True

    def move(self) -> None:
        """
        Move the projectile in the game world.
        
        This method updates the projectile's position based on its velocity.
        """
        # In a real implementation, this would update position based on velocity
        # For now, we'll just print a message to indicate the action
        print("Projectile is moving")

    def interact(self) -> None:
        """
        Handle interactions between the projectile and game elements.
        
        This method manages what happens when the projectile interacts with
        other objects in the game world.
        """
        # In a real implementation, this would handle collisions and effects
        # For now, we'll just print a message to indicate the action
        print("Projectile is interacting with environment")
        
    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            The projectile's current position as (x, y) tuple.
        """
        return self._position
        
    def get_velocity(self) -> Tuple[float, float]:
        """
        Get the current velocity of the projectile.
        
        Returns:
            The projectile's current velocity as (vx, vy) tuple.
        """
        return self._velocity
        
    def is_active(self) -> bool:
        """
        Check if the projectile is still active.
        
        Returns:
            True if the projectile is active, False otherwise.
        """
        return self._active
        
    def deactivate(self) -> None:
        """
        Deactivate the projectile.
        
        This marks the projectile as no longer active, typically after
        it has hit something or gone off-screen.
        """
        self._active = False