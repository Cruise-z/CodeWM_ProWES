"""
Projectile entity module for the tank battle game.

This module defines the Projectile class responsible for projectile movement
and interaction logic.
"""

from typing import Tuple


class Projectile:
    """Represents a projectile fired from a tank."""

    def __init__(self, x: float, y: float) -> None:
        """
        Initialize the projectile with starting position.

        Args:
            x: The initial x-coordinate of the projectile.
            y: The initial y-coordinate of the projectile.
        """
        self._x: float = x
        self._y: float = y
        self._speed: float = 5.0
        self._is_active: bool = True

    def move(self) -> None:
        """
        Move the projectile forward.
        
        This method updates the projectile's position based on its speed.
        """
        self._y += self._speed

    def interact(self) -> None:
        """
        Handle interaction when projectile hits something.
        
        This method deactivates the projectile upon interaction.
        """
        self._is_active = False

    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            tuple[float, float]: The x and y coordinates of the projectile.
        """
        return (self._x, self._y)

    def is_active(self) -> bool:
        """
        Check if the projectile is still active.
        
        Returns:
            bool: True if projectile is active, False otherwise.
        """
        return self._is_active

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box of the projectile.
        
        Returns:
            tuple[float, float, float, float]: The left, top, right, and bottom
            boundaries of the projectile's bounding box.
        """
        # Assuming projectile is a small circle with radius 2 for collision detection
        radius = 2.0
        return (
            self._x - radius,
            self._y - radius,
            self._x + radius,
            self._y + radius
        )