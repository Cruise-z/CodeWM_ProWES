"""
Projectile movement and interaction module for the tank battle game.

This module implements the projectile entity with movement and interaction capabilities.
"""

from typing import Tuple, Optional
import math


class Projectile:
    """
    Projectile entity class representing a projectile in the game.
    
    This class encapsulates the projectile's position, direction, and behavior
    such as movement and interaction with other game objects.
    """

    def __init__(self, position: Tuple[float, float] = (0.0, 0.0),
                 direction: float = 0.0, speed: float = 10.0) -> None:
        """
        Initialize the projectile with position, direction and speed.
        
        Args:
            position: Initial (x, y) coordinates of the projectile
            direction: Initial traveling direction in degrees
            speed: Speed of the projectile
        """
        self._position = position
        self._direction = direction
        self._speed = speed
        self._is_active = True

    def move(self) -> None:
        """
        Move the projectile based on its current direction and speed.
        
        This method updates the projectile's position according to its movement physics.
        """
        if not self._is_active:
            return
            
        x, y = self._position
        # Convert direction to radians for calculation
        rad = math.radians(self._direction)
        new_x = x + self._speed * math.cos(rad)
        new_y = y + self._speed * math.sin(rad)
        self._position = (new_x, new_y)

    def interact(self) -> None:
        """
        Handle interactions of the projectile with game elements.
        
        This method could handle things like collision with walls or other objects.
        For now, it just checks if the projectile is out of bounds.
        """
        # Simple boundary check - deactivate if out of reasonable bounds
        x, y = self._position
        if x < -1000 or x > 1000 or y < -1000 or y > 1000:
            self._is_active = False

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
            Current traveling direction in degrees
        """
        return self._direction

    def get_speed(self) -> float:
        """
        Get the speed of the projectile.
        
        Returns:
            Current speed of the projectile
        """
        return self._speed

    def is_active(self) -> bool:
        """
        Check if the projectile is still active.
        
        Returns:
            True if the projectile is active, False otherwise
        """
        return self._is_active

    def activate(self) -> None:
        """
        Activate the projectile.
        """
        self._is_active = True

    def deactivate(self) -> None:
        """
        Deactivate the projectile.
        """
        self._is_active = False

    def set_position(self, position: Tuple[float, float]) -> None:
        """
        Set the projectile's position.
        
        Args:
            position: New (x, y) coordinates
        """
        self._position = position

    def set_direction(self, direction: float) -> None:
        """
        Set the projectile's traveling direction.
        
        Args:
            direction: New traveling direction in degrees
        """
        self._direction = direction

    def set_speed(self, speed: float) -> None:
        """
        Set the projectile's speed.
        
        Args:
            speed: New speed value
        """
        self._speed = speed