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
            position: The initial (x, y) coordinates of the projectile.
            velocity: The initial (vx, vy) velocity components of the projectile.
        """
        self._position = position
        self._velocity = velocity

    def move(self) -> None:
        """
        Move the projectile based on its velocity.
        
        This method updates the projectile's position according to its velocity.
        For this simplified implementation, we'll just print a message indicating movement.
        """
        print("Projectile moved")

    def interact(self) -> None:
        """
        Handle interactions of the projectile with the environment.
        
        This method would typically check for collisions with walls or other objects,
        but for this simplified implementation, we'll just print a message indicating interaction.
        """
        print("Projectile interacted with environment")