"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interaction logic.
"""

from typing import Optional


class Projectile:
    """
    Projectile entity class for the tank battle game.
    
    This class represents a projectile with position, direction, and movement capabilities.
    """

    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0) -> None:
        """
        Initialize a projectile with position and direction.
        
        Args:
            x: X coordinate of the projectile's position
            y: Y coordinate of the projectile's position
            direction: Direction the projectile is moving in degrees
        """
        self._x = x
        self._y = y
        self._direction = direction
        self._active = False

    def set_position(self, x: float, y: float) -> None:
        """
        Set the projectile's position.
        
        Args:
            x: New X coordinate
            y: New Y coordinate
        """
        self._x = x
        self._y = y

    def set_direction(self, direction: float) -> None:
        """
        Set the projectile's direction.
        
        Args:
            direction: New direction in degrees
        """
        self._direction = direction

    def activate(self) -> None:
        """
        Activate the projectile.
        """
        self._active = True

    def deactivate(self) -> None:
        """
        Deactivate the projectile.
        """
        self._active = False

    def is_active(self) -> bool:
        """
        Check if the projectile is active.
        
        Returns:
            True if the projectile is active, False otherwise
        """
        return self._active

    def move(self, distance: float = 1.0) -> None:
        """
        Move the projectile forward in its current direction.
        
        Args:
            distance: Distance to move forward
        """
        if not self._active:
            return
            
        # Simple movement logic - in a real game this would involve trigonometry
        # to calculate new position based on direction
        self._x += distance * 0.1  # Placeholder movement logic
        self._y += distance * 0.1  # Placeholder movement logic

    def interact(self, other: object) -> Optional[bool]:
        """
        Handle interaction with another object.
        
        Args:
            other: The object to interact with
            
        Returns:
            True if interaction was successful, False otherwise, None if not applicable
        """
        # Placeholder for interaction logic
        # In a real implementation, this might check for collisions or other interactions
        return None