"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interaction logic.
"""

from typing import Optional
from tank_battle_game.tank import Tank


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
        self._x += distance * 0.2  # Placeholder movement logic
        self._y += distance * 0.2  # Placeholder movement logic

    def interact(self, tank: Tank) -> bool:
        """
        Handle interaction between the projectile and a tank.
        
        Args:
            tank: The tank to interact with
            
        Returns:
            True if interaction was successful, False otherwise
        """
        if not self._active:
            return False
            
        # Simple interaction logic - in a real game this would involve
        # more complex physics and game mechanics
        tank_x, tank_y = tank.get_position()
        
        # Check if projectile is near the tank (simple distance check)
        distance_squared = (self._x - tank_x) ** 2 + (self._y - tank_y) ** 2
        if distance_squared < 1.0:  # Threshold for interaction
            # Projectile hits the tank
            self._active = False
            return True
            
        return False

    def set_position(self, x: float, y: float) -> None:
        """
        Set the position of the projectile.
        
        Args:
            x: New X coordinate
            y: New Y coordinate
        """
        self._x = x
        self._y = y

    def set_direction(self, direction: float) -> None:
        """
        Set the direction of the projectile.
        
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
        Check if the projectile is currently active.
        
        Returns:
            True if active, False otherwise
        """
        return self._active

    def get_position(self) -> tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            Tuple of (x, y) coordinates
        """
        return (self._x, self._y)

    def get_direction(self) -> float:
        """
        Get the current direction of the projectile.
        
        Returns:
            Direction in degrees
        """
        return self._direction