"""
Projectile movement and interaction module for the tank battle game.

This module implements the Projectile class which handles projectile movement
and interactions within the game environment.
"""

from typing import Optional
from tank_battle_game.tank import Tank


class Projectile:
    """Represents a projectile fired from a tank in the battle game."""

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
        self._speed = 5.0  # Units per game tick

    def move(self) -> None:
        """
        Move the projectile forward based on its current direction.
        
        This method updates the projectile's position according to its direction
        and speed. Implementation details are left to the specific game mechanics.
        """
        # Calculate new position based on direction and speed
        # For simplicity, assuming direction is in degrees and using basic trigonometry
        import math
        rad = math.radians(self._direction)
        self._x += self._speed * math.cos(rad)
        self._y += self._speed * math.sin(rad)

    def interact(self) -> None:
        """
        Handle interactions between the projectile and the environment.
        
        This method could handle things like terrain interaction, wall bouncing,
        or other environmental effects. For now, it's a placeholder.
        """
        # Placeholder for interaction logic
        # Could check boundaries, terrain effects, etc.
        pass

    def is_active(self) -> bool:
        """
        Check if the projectile is still active.
        
        Returns:
            True if the projectile is active, False otherwise
        """
        # For simplicity, consider projectile inactive if it goes off-screen
        # In a real game, this might be based on distance traveled or hit detection
        return self._active and 0 <= self._x <= 1000 and 0 <= self._y <= 1000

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
    def active(self) -> bool:
        """Get whether the projectile is active."""
        return self._active

    def deactivate(self) -> None:
        """Deactivate the projectile."""
        self._active = False