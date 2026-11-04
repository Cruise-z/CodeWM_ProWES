"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interaction logic.
"""

from typing import Tuple


class Projectile:
    """Represents a projectile in the battle game with movement and interaction capabilities."""

    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), velocity: Tuple[float, float] = (0.0, 0.0)) -> None:
        """
        Initialize the projectile with a position and velocity.
        
        Args:
            position: Initial position of the projectile as (x, y) tuple
            velocity: Initial velocity of the projectile as (vx, vy) tuple
        """
        self._position = position
        self._velocity = velocity

    def move(self) -> None:
        """
        Move the projectile based on its velocity.
        
        This method updates the projectile's position according to its velocity.
        For this simplified implementation we'll just print a message to indicate movement.
        """
        print("Projectile moved")

    def interact(self) -> None:
        """
        Handle interactions of the projectile with the environment.
        
        This method would typically check for collisions with walls or other objects,
        but for this simplified implementation we'll just print a message to indicate interaction.
        """
        print("Projectile interacted with environment")