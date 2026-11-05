"""
Projectile movement and interaction module for the tank battle game.

This module implements the projectile entity with movement and interaction
capabilities.
"""

from typing import Tuple, Optional
import math


class Projectile:
    """
    Projectile entity class representing a bullet fired from a tank.
    
    This class encapsulates the projectile's position, direction, and behavior
    such as movement and interaction with other game objects.
    """

    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), 
                 direction: float = 0.0, speed: float = 10.0) -> None:
        """
        Initialize the projectile with a position, direction, and speed.
        
        Args:
            position: Initial (x, y) coordinates of the projectile
            direction: Initial direction in degrees (0 = right)
            speed: Movement speed of the projectile
        """
        self._position = position
        self._direction = direction
        self._speed = speed
        self._active = False

    def move(self) -> None:
        """
        Move the projectile based on its current direction and speed.
        
        This method updates the projectile's position according to its direction
        and movement speed.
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
        Handle interactions of the projectile with other game objects.
        
        This method could implement collision detection with walls,
        tanks, or other obstacles. Currently it just marks the projectile
        as inactive after moving.
        """
        # In a more complex implementation, this might check for collisions
        # and trigger appropriate responses
        
        # For now, simply deactivate the projectile after one move
        # In a real game, this would depend on collision detection results
        self._active = False

    def activate(self, position: Tuple[float, float], direction: float) -> None:
        """
        Activate the projectile at a given position and direction.
        
        Args:
            position: Starting (x, y) coordinates of the projectile
            direction: Direction in degrees (0 = right)
        """
        self._position = position
        self._direction = direction
        self._active = True

    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            Current (x, y) coordinates of the projectile
        """
        return self._position

    def is_active(self) -> bool:
        """
        Check if the projectile is currently active.
        
        Returns:
            True if the projectile is active, False otherwise
        """
        return self._active