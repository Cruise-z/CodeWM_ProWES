"""
Projectile movement and interaction module for the tank battle game.

This module implements the Projectile class which handles projectile movement
and interaction with the game environment.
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
            direction: Direction the projectile is traveling in degrees
            speed: Speed of the projectile movement
        """
        self._x = x
        self._y = y
        self._direction = direction
        self._speed = speed

    def move(self, distance: Optional[float] = None) -> None:
        """
        Move the projectile forward in its current direction.
        
        Args:
            distance: Distance to move forward. If None, uses the projectile's speed.
        """
        # Use provided distance or default to speed
        move_distance = distance if distance is not None else self._speed
        
        # Simple movement logic - in a real game this would involve trigonometry
        # to calculate new position based on direction
        self._x += move_distance * 0.1  # Simplified movement logic
        self._y += move_distance * 0.1  # Simplified movement logic

    def interact(self) -> str:
        """
        Handle interaction of the projectile with the game environment.
        
        Returns:
            A string describing the interaction result.
        """
        # In a more complex implementation, this might check for collisions
        # or trigger effects when the projectile interacts with objects
        return "Projectile interacted with environment"