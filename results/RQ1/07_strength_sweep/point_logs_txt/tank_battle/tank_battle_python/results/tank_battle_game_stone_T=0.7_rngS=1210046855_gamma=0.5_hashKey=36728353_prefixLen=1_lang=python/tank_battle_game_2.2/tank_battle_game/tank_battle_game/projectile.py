"""
Projectile movement and interaction module for the tank battle game.

This module implements the projectile movement and interaction logic,
representing a key domain entity in the game.
"""

from typing import Optional


class Projectile:
    """Represents a projectile in the battle game with movement and interaction capabilities."""

    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0) -> None:
        """
        Initialize a projectile with position and direction.

        Args:
            x: X coordinate of the projectile's position
            y: Y coordinate of the projectile's position
            direction: Direction the projectile is moving in degrees
        """
        self._x = x
        self._y = y
        self._direction = direction

    def move(self, distance: float = 1.0) -> None:
        """
        Move the projectile forward in its current direction.

        Args:
            distance: Distance to move forward (default: 1.0)
        """
        # In a real implementation, this would update position based on direction
        # For now, we'll just print a message to indicate movement
        print(f"Projectile moved forward by {distance} units")

    def interact(self) -> Optional[str]:
        """
        Handle interactions when the projectile is fired.

        Returns:
            A string indicating the interaction result, or None if no interaction occurs.
        """
        # In a real implementation, this might handle collisions or other interactions
        # For now, we'll just print a message to indicate interaction
        print("Projectile interacted with environment")
        return "Interaction completed"