"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interaction logic.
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
        self._active = True
    
    def move(self) -> None:
        """
        Move the projectile based on its velocity.
        
        This method updates the projectile's position according to its velocity.
        """
        if self._active:
            # Update position based on velocity
            new_x = self._position[0] + self._velocity[0]
            new_y = self._position[1] + self._velocity[1]
            self._position = (new_x, new_y)
    
    def interact(self) -> None:
        """
        Handle interaction of the projectile with the environment.
        
        This method would contain logic for what happens when the projectile
        interacts with obstacles, targets, or other game elements.
        """
        # Placeholder for interaction logic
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
    
    @property
    def active(self) -> bool:
        """
        Check if the projectile is active.
        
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