"""
Projectile entity module for the tank battle game.

This module implements the Projectile class with movement and interaction capabilities.
"""

from typing import Tuple


class Projectile:
    """Represents a projectile fired from a tank in the battle game."""

    def __init__(self, x: float, y: float) -> None:
        """
        Initialize the projectile with a starting position.
        
        Args:
            x (float): Initial x-coordinate of the projectile.
            y (float): Initial y-coordinate of the projectile.
        """
        self._x: float = x
        self._y: float = y
        self._velocity_x: float = 5.0
        self._velocity_y: float = 0.0

    def move(self) -> None:
        """
        Move the projectile in the game world.
        
        This method updates the projectile's position based on its velocity.
        """
        self._x += self._velocity_x
        self._y += self._velocity_y

    def interact(self) -> None:
        """
        Handle interactions of the projectile with the game environment.
        
        In a real implementation, this might include effects like gravity,
        terrain interaction, or other environmental factors.
        """
        # Simple interaction - in a real game this would be more complex
        pass

    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            Tuple[float, float]: The x and y coordinates of the projectile.
        """
        return (self._x, self._y)