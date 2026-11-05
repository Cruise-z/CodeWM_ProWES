"""
Tank domain entity module for the tank battle game.

This module implements the Tank class which handles tank movement and firing logic.
"""

from typing import Optional


class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""

    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0) -> None:
        """
        Initialize a tank with position and direction.

        Args:
            x: X coordinate of the tank's position
            y: Y coordinate of the tank's position
            direction: Direction the tank is facing in degrees
        """
        self._x = x
        self._y = y
        self._direction = direction

    def move(self) -> None:
        """
        Move the tank forward in its current direction.
        
        This method would typically update the tank's position based on its
        current direction and speed, but for this simple implementation we'll
        just log that movement occurred.
        """
        print(f"Tank moved to position ({self._x}, {self._y}) facing {self._direction} degrees")

    def fire(self) -> Optional[bool]:
        """
        Fire a projectile from the tank.
        
        Returns:
            bool: True if projectile was fired successfully, None otherwise.
        """
        print("Tank fired a projectile")
        return True