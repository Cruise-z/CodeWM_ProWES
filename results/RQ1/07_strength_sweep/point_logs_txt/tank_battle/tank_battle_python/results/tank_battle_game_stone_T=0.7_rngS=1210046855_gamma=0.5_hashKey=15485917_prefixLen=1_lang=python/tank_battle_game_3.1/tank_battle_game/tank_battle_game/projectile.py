"""
Projectile entity module for the tank battle game.

This module defines the Projectile class responsible for projectile movement
and interaction logic.
"""

from typing import Optional
from tank_battle_game.tank import Tank


class Projectile:
    """Represents a projectile fired from a tank."""

    def __init__(self, x: float, y: float) -> None:
        """
        Initialize the projectile with position.

        Args:
            x (float): Initial x-coordinate of the projectile.
            y (float): Initial y-coordinate of the projectile.
        """
        self._x: float = x
        self._y: float = y
        self._speed: float = 5.0

    def move(self) -> None:
        """
        Move the projectile forward.

        This method updates the projectile's position based on its speed.
        """
        # Move the projectile forward (in y-direction for simplicity)
        self._y += self._speed

    def interact(self) -> None:
        """
        Handle interaction when the projectile collides with something.

        This method could implement damage logic or other effects.
        """
        # Placeholder for interaction logic
        # For now, we just mark the projectile as interacted
        pass

    def get_position(self) -> tuple[float, float]:
        """
        Get the current position of the projectile.

        Returns:
            tuple[float, float]: The (x, y) coordinates of the projectile.
        """
        return (self._x, self._y)

    def is_off_screen(self, screen_height: float = 100.0) -> bool:
        """
        Check if the projectile is off the screen.

        Args:
            screen_height (float): The height of the game screen.

        Returns:
            bool: True if the projectile is off screen, False otherwise.
        """
        return self._y > screen_height