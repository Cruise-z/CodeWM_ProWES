"""
Projectile movement and interaction module for the tank battle game.

This module implements the projectile entity with movement and interaction capabilities.
"""

from typing import Tuple, Optional
import math


class Projectile:
    """
    Projectile entity class representing a bullet fired from a tank.
    
    This class encapsulates the behavior of a projectile including movement and interactions.
    """

    def __init__(self, position: Tuple[float, float] = (0.0, 0.0),
                 direction: float = 0.0, speed: float = 10.0) -> None:
        """
        Initialize the projectile with position, direction, and speed.
        
        Args:
            position: Initial (x, y) coordinates of the projectile
            direction: Initial firing direction in degrees
            speed: Speed of the projectile
        """
        self._position = position
        self._direction = direction
        self._speed = speed
        self._active = False

    def move(self) -> None:
        """
        Move the projectile based on its current direction and speed.
        
        This method updates the projectile's position according to its movement physics.
        """
        if not self._active:
            return
            
        x, y = self._position
        
        # Convert direction to radians for calculation
        rad = math.radians(self._direction)
        
        # Calculate new position
        new_x = x + self._speed * math.cos(rad)
        new_y = y + self._speed * math.sin(rad)
        
        self._position = (new_x, new_y)

    def interact(self) -> None:
        """
        Handle projectile interactions.
        
        This method manages interactions such as collisions or boundary checks.
        """
        # For now, just check if projectile is out of bounds
        # In a more complex implementation, this would handle collisions
        x, y = self._position
        
        # Simple boundary check - if projectile goes off screen, deactivate it
        # Assuming screen bounds are -1000 to 1000 for both x and y
        if x < -1000 or x > 1000 or y < -1000 or y > 1000:
            self._active = False

    def activate(self, position: Tuple[float, float], direction: float) -> None:
        """
        Activate the projectile at given position and direction.
        
        Args:
            position: Starting (x, y) coordinates
            direction: Firing direction in degrees
        """
        self._position = position
        self._direction = direction
        self._active = True

    def deactivate(self) -> None:
        """
        Deactivate the projectile.
        """
        self._active = False

    def is_active(self) -> bool:
        """
        Check if the projectile is currently active.
        
        Returns:
            True if projectile is active, False otherwise
        """
        return self._active

    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            Current (x, y) coordinates
        """
        return self._position

    def get_direction(self) -> float:
        """
        Get the current direction of the projectile.
        
        Returns:
            Current direction in degrees
        """
        return self._direction