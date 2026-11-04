"""
Projectile movement and interaction module for the tank battle game.

This module implements the projectile entity with movement and interaction
capabilities for the tank battle game.
"""

from typing import Tuple


class Projectile:
    """
    Projectile entity class representing a bullet fired from a tank.
    
    This class handles projectile movement, position tracking, and interaction
    with game objects.
    """

    def __init__(self, x: float = 0.0, y: float = 0.0, speed: float = 5.0) -> None:
        """
        Initialize the projectile with starting position and speed.
        
        Args:
            x: Initial X coordinate of the projectile (default: 0.0)
            y: Initial Y coordinate of the projectile (default: 0.0)
            speed: Movement speed of the projectile (default: 5.0)
        """
        self._x: float = x
        self._y: float = y
        self._speed: float = speed
        self._active: bool = True

    def move(self, dx: float = 0.0, dy: float = 1.0) -> None:
        """
        Move the projectile by the specified delta values.
        
        Args:
            dx: Change in X coordinate
            dy: Change in Y coordinate
        """
        self._x += dx * self._speed
        self._y += dy * self._speed

    def interact(self) -> None:
        """
        Handle interaction when the projectile hits something.
        
        This method is called when the projectile collides with an object.
        """
        # For now, simply deactivate the projectile on interaction
        self._active = False

    def is_active(self) -> bool:
        """
        Check if the projectile is still active.
        
        Returns:
            True if the projectile is active, False otherwise
        """
        return self._active

    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            Tuple containing (x, y) coordinates
        """
        return (self._x, self._y)