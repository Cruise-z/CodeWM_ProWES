"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interaction logic.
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

    def move(self) -> None:
        """
        Move the projectile based on its velocity.
        
        Updates the projectile's position based on its current velocity.
        """
        # In a real implementation, this would update position based on velocity
        # For now, we'll just print a message to indicate movement
        print(f"Projectile moved to position {self._position} with velocity {self._velocity}")

    def interact(self) -> None:
        """
        Handle interaction of the projectile with the environment.
        
        This method would typically handle things like terrain interaction,
        enemy hit detection, etc.
        """
        # In a real implementation, this would handle interactions
        # For now, we'll just print a message to indicate interaction
        print("Projectile interacted with environment")
        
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