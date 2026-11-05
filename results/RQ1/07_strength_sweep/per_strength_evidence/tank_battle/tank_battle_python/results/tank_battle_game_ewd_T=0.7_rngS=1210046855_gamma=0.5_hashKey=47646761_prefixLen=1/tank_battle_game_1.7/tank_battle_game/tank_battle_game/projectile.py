"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interaction behaviors.
"""

from typing import Tuple, Optional
import math


class Projectile:
    """
    Projectile entity class representing a bullet fired by a tank.
    
    This class encapsulates the behavior of a projectile including movement and interaction capabilities.
    """

    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), 
                 direction: float = 0.0, speed: float = 10.0) -> None:
        """
        Initialize the projectile with a position, direction, and speed.
        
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
            
        # Calculate movement vector
        rad = math.radians(self._direction)
        dx = math.cos(rad) * self._speed
        dy = math.sin(rad) * self._speed
        
        # Update position
        x, y = self._position
        self._position = (x + dx, y + dy)
        
    def interact(self) -> None:
        """
        Handle projectile interaction with environment or other entities.
        
        This method could be extended to handle wall collisions, enemy hits, etc.
        """
        # For now, we just mark the projectile as inactive after moving
        # In a more complex implementation, this might check for collisions
        # and set active to False if the projectile hits something
        pass
        
    def activate(self, position: Tuple[float, float], direction: float) -> None:
        """
        Activate the projectile at a given position and direction.
        
        Args:
            position: Starting (x, y) coordinates
            direction: Traveling direction in degrees
        """
        self._position = position
        self._direction = direction
        self._active = True
        
    def deactivate(self) -> None:
        """
        Deactivate the projectile.
        """
        self._active = False
        
    @property
    def position(self) -> Tuple[float, float]:
        """Get current projectile position."""
        return self._position
        
    @property
    def direction(self) -> float:
        """Get current projectile direction."""
        return self._direction
        
    @property
    def active(self) -> bool:
        """Check if projectile is currently active."""
        return self._active