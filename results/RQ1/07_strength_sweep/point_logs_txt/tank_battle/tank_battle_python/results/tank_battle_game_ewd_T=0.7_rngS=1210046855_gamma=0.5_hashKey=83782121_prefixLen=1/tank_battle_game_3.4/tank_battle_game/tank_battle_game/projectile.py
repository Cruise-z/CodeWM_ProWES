"""
Projectile domain entity module for the tank battle game.

This module implements the Projectile class which handles projectile movement
and interaction logic.
"""

from typing import Optional
from tank_battle_game.tank import Tank


class Projectile:
    """Represents a projectile fired from a tank with movement and interaction capabilities."""

    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0) -> None:
        """
        Initialize a projectile with position and direction.
        
        Args:
            x: X coordinate of the projectile's position
            y: Y coordinate of the projectile's position
            direction: Direction the projectile is traveling in degrees
        """
        self._x = x
        self._y = y
        self._direction = direction
        self._active = True

    def move(self) -> None:
        """
        Move the projectile forward based on its current direction.
        
        This method updates the projectile's position according to its direction
        and movement speed. Implementation details are left to the specific
        game mechanics.
        """
        # In a more complex implementation, this would move the projectile
        # based on direction and speed. For now, we just mark it as moved.
        pass

    def interact(self) -> None:
        """
        Handle interactions between the projectile and the environment.
        
        This could include checking against terrain, other objects, etc.
        Implementation details are left to the specific game mechanics.
        """
        # Placeholder for interaction logic
        pass

    def is_active(self) -> bool:
        """
        Check if the projectile is still active (i.e., hasn't hit anything or gone out of bounds).
        
        Returns:
            True if the projectile is active, False otherwise
        """
        return self._active

    def deactivate(self) -> None:
        """
        Deactivate the projectile.
        
        This marks the projectile as no longer active, typically after it has
        hit something or gone out of bounds.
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