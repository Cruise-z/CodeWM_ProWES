"""
Projectile movement and interaction module for the tank battle game.

This module implements the Projectile class which handles projectile movement
and interaction logic.
"""

from typing import Tuple


class Projectile:
    """Represents a projectile in the battle game with movement and interaction capabilities."""

    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), velocity: Tuple[float, float] = (0.0, 0.0)) -> None:
        """
        Initialize the projectile with a position and velocity.
        
        Args:
            position: The initial position of the projectile as (x, y) coordinates.
            velocity: The initial velocity of the projectile as (vx, vy) components.
        """
        self._position = position
        self._velocity = velocity

    def move(self) -> None:
        """
        Move the projectile based on its velocity.
        
        This method updates the projectile's position according to its velocity.
        For this basic implementation, we'll just print a message.
        """
        print("Projectile is moving")

    def interact(self) -> None:
        """
        Handle interaction of the projectile with the environment.
        
        This method would typically check for collisions with targets or obstacles,
        but for this basic implementation we'll just print a message.
        """
        print("Projectile is interacting with environment")