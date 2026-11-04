"""
Tank domain entity module for the tank battle game.

This module implements the tank movement and firing logic,
representing a key domain entity in the game.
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

    def move(self, distance: float = 1.0) -> None:
        """
        Move the tank forward in its current direction.

        Args:
            distance: Distance to move forward (default: 1.0)
        """
        # In a real implementation, this would update position based on direction
        # For now, we'll just print a message to indicate movement
        print(f"Tank moved forward by {distance} units")

    def fire(self) -> Optional[str]:
        """
        Fire a projectile from the tank.

        Returns:
            A string indicating the projectile was fired, or None if no projectile
            can be fired (e.g., if already firing).
        """
        # In a real implementation, this would create a projectile
        # For now, we'll just print a message to indicate firing
        print("Tank fired a projectile")
        return "Projectile fired"