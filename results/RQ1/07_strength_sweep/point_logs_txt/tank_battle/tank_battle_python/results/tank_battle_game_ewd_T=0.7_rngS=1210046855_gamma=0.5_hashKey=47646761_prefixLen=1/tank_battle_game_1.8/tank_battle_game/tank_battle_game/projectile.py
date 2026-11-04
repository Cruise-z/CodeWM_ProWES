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
        rad = math.radians(self._direction)
        dx = self._speed * math.cos(rad)
        dy = self._speed * math.sin(rad)
        
        # Update position
        x, y = self._position
        self._position = (x + dx, y + dy)
    
    def interact(self, other_objects: list) -> None:
        """
        Handle interactions between the projectile and other game objects.
        
        Args:
            other_objects: List of game objects to interact with
        """
        # Placeholder for interaction logic
        # This could include hit detection with tanks, walls, etc.
        pass
    
    def fire(self, position: Tuple[float, float], direction: float) -> None:
        """
        Fire the projectile from a given position and direction.
        
        Args:
            position: Starting (x, y) coordinates
            direction: Traveling direction in degrees
        """
        self._position = position
        self._direction = direction
        self._active = True
    
    def stop(self) -> None:
        """
        Stop the projectile and mark it as inactive.
        """
        self._active = False
    
    @property
    def position(self) -> Tuple[float, float]:
        """Get the current position of the projectile."""
        return self._position
    
    @property
    def active(self) -> bool:
        """Check if the projectile is currently active."""
        return self._active
    
    @property
    def direction(self) -> float:
        """Get the current direction of the projectile."""
        return self._direction