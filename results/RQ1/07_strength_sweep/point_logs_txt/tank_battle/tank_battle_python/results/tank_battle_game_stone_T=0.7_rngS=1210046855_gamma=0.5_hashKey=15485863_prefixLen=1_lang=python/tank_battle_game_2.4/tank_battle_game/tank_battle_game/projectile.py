"""
Projectile domain entity module for the tank battle game.

This module implements the Projectile class with movement and interaction capabilities.
"""

from typing import Optional


class Projectile:
    """Represents a projectile fired from a tank in the battle game."""
    
    def __init__(self, x: float = 0.0, y: float = 0.0, speed: float = 1.0) -> None:
        """
        Initialize a projectile with starting position and speed.
        
        Args:
            x: Initial x-coordinate of the projectile
            y: Initial y-coordinate of the projectile
            speed: Speed of the projectile movement
        """
        self._x: float = x
        self._y: float = y
        self._speed: float = speed
        self._active: bool = True
    
    def move(self, dx: float = 0.0, dy: float = 0.0) -> None:
        """
        Move the projectile by the specified delta coordinates.
        
        Args:
            dx: Change in x-coordinate
            dy: Change in y-coordinate
        """
        self._x += dx * self._speed
        self._y += dy * self._speed
    
    def interact(self) -> None:
        """
        Handle interaction when the projectile collides with something.
        
        This method can be extended to implement different behaviors on impact.
        """
        # Mark projectile as inactive upon interaction
        self._active = False
    
    def is_active(self) -> bool:
        """
        Check if the projectile is still active.
        
        Returns:
            True if the projectile is active, False otherwise
        """
        return self._active
    
    def get_position(self) -> tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            A tuple containing the x and y coordinates
        """
        return (self._x, self._y)
    
    def get_speed(self) -> float:
        """
        Get the speed of the projectile.
        
        Returns:
            The speed of the projectile
        """
        return self._speed