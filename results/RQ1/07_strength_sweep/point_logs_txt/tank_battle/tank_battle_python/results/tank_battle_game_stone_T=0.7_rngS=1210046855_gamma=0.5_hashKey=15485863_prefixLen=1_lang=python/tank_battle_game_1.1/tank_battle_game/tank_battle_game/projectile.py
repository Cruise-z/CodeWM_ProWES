"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement
and interaction logic.
"""

from typing import Tuple


class Projectile:
    """Represents a projectile in the battle game."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0),
                 velocity: Tuple[float, float] = (0.0, 0.0)) -> None:
        """
        Initialize a projectile with position and velocity.
        
        Args:
            position: Initial position of the projectile as (x, y) tuple
            velocity: Initial velocity of the projectile as (vx, vy) tuple
        """
        self._position = position
        self._velocity = velocity
    
    def move(self, time_step: float = 1.0) -> None:
        """
        Move the projectile based on its velocity.
        
        Args:
            time_step: Time step for the movement calculation
        """
        # Update position based on velocity and time step
        x, y = self._position
        vx, vy = self._velocity
        self._position = (x + vx * time_step, y + vy * time_step)
    
    def interact(self, other_object: object) -> bool:
        """
        Handle interaction with another game object.
        
        Args:
            other_object: The object to interact with
            
        Returns:
            bool: True if interaction was successful, False otherwise
        """
        # Simplified interaction logic
        # In a real implementation this would handle collisions
        # or other interactions with game objects
        return True
    
    @property
    def position(self) -> Tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            The projectile's position as (x, y) tuple
        """
        return self._position
    
    @property
    def velocity(self) -> Tuple[float, float]:
        """
        Get the current velocity of the projectile.
        
        Returns:
            The projectile's velocity as (vx, vy) tuple
        """
        return self._velocity