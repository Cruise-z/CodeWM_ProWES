"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interaction logic.
"""

from typing import Tuple


class Projectile:
    """Represents a projectile in the battle game with movement and interaction capabilities."""

    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), velocity: Tuple[float, float] = (0.0, 0.0)) -> None:
        """
        Initialize a projectile with a given position and velocity.
        
        Args:
            position: Initial position of the projectile as (x, y) tuple
            velocity: Initial velocity of the projectile as (vx, vy) tuple
        """
        self._position = position
        self._velocity = velocity

    def move(self) -> None:
        """
        Move the projectile based on its current velocity.
        
        This method updates the projectile's position according to its current 
        velocity.
        """
        # In a real implementation, this would calculate new position
        # based on velocity, but for now we'll just print a message
        print("Projectile moved")

    def interact(self) -> None:
        """
        Handle interaction of the projectile with the environment.
        
        This method would typically check for collisions or other environmental effects.
        """
        # In a real implementation, this would handle interactions
        # but for now we'll just print a message
        print("Projectile interacted with environment")