"""
Projectile domain entity module for the tank battle game.

This module implements the Projectile class which handles projectile movement
and interaction with the game environment.
"""

from typing import Optional
from tank_battle_game.tank import Tank


class Projectile:
    """Represents a projectile fired from a tank with movement and interaction capabilities."""

    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0, speed: float = 5.0) -> None:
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
        self._active = True

    def move(self) -> None:
        """
        Move the projectile based on its direction and speed.
        
        Updates the projectile's position according to its current direction
        and speed. Implementation details are left to the specific game mechanics.
        """
        # In a more complex implementation, this would update position
        # based on direction and speed
        pass

    def interact(self) -> None:
        """
        Handle interactions between the projectile and the game environment.
        
        This could include checking against boundaries, other objects, etc.
        """
        # Implementation would depend on game mechanics
        pass

    def is_active(self) -> bool:
        """
        Check if the projectile is still active (within bounds, not destroyed).
        
        Returns:
            True if the projectile is active, False otherwise
        """
        return self._active

    def deactivate(self) -> None:
        """
        Deactivate the projectile (mark as destroyed or out of bounds).
        
        This prevents further processing of the projectile in the game loop.
        """
        self._active = False

    @property
    def x(self) -> float:
        """Get the projectile's X coordinate."""
        return self._x

    @property
    def y(self) -> float:
        """Get the projectile's Y coordinate."""
        return self._y

    @property
    def direction(self) -> float:
        """Get the projectile's direction in degrees."""
        return self._direction

    @property
    def speed(self) -> float:
        """Get the projectile's speed."""
        return self._speed