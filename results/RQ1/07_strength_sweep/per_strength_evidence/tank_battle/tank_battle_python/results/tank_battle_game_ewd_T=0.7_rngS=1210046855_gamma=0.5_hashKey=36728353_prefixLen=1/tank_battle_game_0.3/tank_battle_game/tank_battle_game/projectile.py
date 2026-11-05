"""
Projectile movement and interaction module for the tank battle game.

This module implements the Projectile class which handles projectile movement
and interaction logic within the game.
"""

from typing import Optional


class Projectile:
    """Represents a projectile in the battle game with movement and interaction capabilities."""

    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0, speed: float = 1.0) -> None:
        """
        Initialize a projectile with position, direction, and speed.

        Args:
            x: X coordinate of the projectile's position
            y: Y coordinate of the projectile's position
            direction: Direction the projectile is moving in degrees
            speed: Speed of the projectile movement
        """
        self._x = x
        self._y = y
        self._direction = direction
        self._speed = speed

    def move(self) -> None:
        """
        Move the projectile forward in its current direction.
        
        This method updates the projectile's position based on its direction
        and speed. For this simple implementation, we'll just log that movement occurred.
        """
        print(f"Projectile moved to position ({self._x}, {self._y}) traveling at {self._speed} speed")

    def interact(self) -> Optional[bool]:
        """
        Interact with the game environment (e.g., hit walls, targets).
        
        Returns:
            bool: True if interaction was processed successfully, None otherwise.
        """
        print("Projectile interacted with environment")
        return True