"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interaction logic.
"""

from typing import Optional


class Projectile:
    """Represents a projectile in the battle game."""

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
        # Simple movement logic - in a real implementation this would involve
        # trigonometric calculations based on direction
        self._x += distance * 0.2
        self._y += distance * 0.2

    def interact(self) -> Optional[str]:
        """
        Interact with the environment or other game objects.
        
        Returns:
            A string describing the interaction, or None if no interaction occurs.
        """
        # In a more complex implementation, this might check for collisions
        # or trigger effects when interacting with terrain or other objects
        return "Projectile interacted with environment"