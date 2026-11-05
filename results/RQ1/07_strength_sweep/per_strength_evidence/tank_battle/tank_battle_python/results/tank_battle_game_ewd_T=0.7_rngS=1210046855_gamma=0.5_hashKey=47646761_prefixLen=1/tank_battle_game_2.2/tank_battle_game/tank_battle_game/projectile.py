"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interaction behaviors.
"""

from typing import Tuple, Optional
import math


class Projectile:
    """
    Projectile entity class representing a bullet fired from a tank.
    
    This class encapsulates the behavior of a projectile including movement and interaction with game elements.
    """

    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), 
                 direction: float = 0.0, speed: float = 10.0) -> None:
        """
        Initialize the projectile with position, direction, and speed.
        
        Args:
            position: Initial (x, y) coordinates of the projectile
            direction: Initial traveling direction in degrees (0 = right)
            speed: Speed of the projectile in units per tick
        """
        self._position = position
        self._direction = direction
        self._speed = speed
        self._active = False  # Whether the projectile is currently in flight
        
    def move(self) -> None:
        """
        Move the projectile based on its current direction and speed.
        """
        if not self._active:
            return
            
        # Calculate movement vector based on direction
        radians = math.radians(self._direction)
        dx = math.cos(radians) * self._speed
        dy = math.sin(radians) * self._speed
        
        # Update position
        x, y = self._position
        self._position = (x + dx, y + dy)
        
    def interact(self) -> None:
        """
        Handle interaction of the projectile with game elements.
        
        This method could be extended to handle collisions with tanks, walls, etc.
        """
        # For now, we'll just mark the projectile as inactive after moving
        # In a more complex implementation, this might check for collisions
        # and trigger effects or remove the projectile
        pass
        
    def activate(self, position: Tuple[float, float], direction: float) -> None:
        """
        Activate the projectile at a given position and direction.
        
        Args:
            position: Starting (x, y) coordinates of the projectile
            direction: Traveling direction in degrees (0 = right)
        """
        self._position = position
        self._direction = direction
        self._active = True
        
    def deactivate(self) -> None:
        """
        Deactivate the projectile, removing it from flight.
        """
        self._active = False
        
    def is_active(self) -> bool:
        """
        Check if the projectile is currently active (in flight).
        
        Returns:
            True if the projectile is active, False otherwise
        """
        return self._active
        
    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            Current (x, y) coordinates of the projectile
        """
        return self._position
        
    def get_direction(self) -> float:
        """
        Get the current direction of the projectile.
        
        Returns:
            Current traveling direction in degrees
        """
        return self._direction