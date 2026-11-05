"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interaction logic.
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
            direction: Initial traveling direction in degrees
            speed: Speed of the projectile
        """
        self._position = position
        self._direction = direction
        self._speed = speed
        self._active = False
        
    def move(self) -> None:
        """
        Move the projectile based on its current direction and speed.
        
        This method updates the projectile's position according to its movement parameters.
        """
        if not self._active:
            return
            
        # Convert direction to radians for calculation
        rad = math.radians(self._direction)
        x, y = self._position
        new_x = x + self._speed * math.cos(rad)
        new_y = y + self._speed * math.sin(rad)
        self._position = (new_x, new_y)
        
    def interact(self) -> None:
        """
        Handle interactions of the projectile with game elements.
        
        This method could implement behaviors like hitting targets or boundaries.
        """
        # Placeholder for interaction logic
        # In a real implementation, this might check for collisions or other events
        pass
        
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
        
    def set_position(self, position: Tuple[float, float]) -> None:
        """
        Set the position of the projectile.
        
        Args:
            position: New (x, y) coordinates for the projectile
        """
        self._position = position
        
    def set_direction(self, direction: float) -> None:
        """
        Set the direction of the projectile.
        
        Args:
            direction: New traveling direction in degrees
        """
        self._direction = direction
        
    def activate(self) -> None:
        """
        Activate the projectile for movement.
        """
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
            True if the projectile is active, False otherwise
        """
        return self._active