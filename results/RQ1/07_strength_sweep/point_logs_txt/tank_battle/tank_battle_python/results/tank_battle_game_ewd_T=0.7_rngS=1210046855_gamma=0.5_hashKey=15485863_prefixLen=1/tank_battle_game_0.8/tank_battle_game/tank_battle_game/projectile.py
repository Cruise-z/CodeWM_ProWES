"""
Projectile domain entity module for the tank battle game.

This module implements the projectile entity with movement and interaction capabilities.
"""

from typing import Optional
from math import cos, sin, radians


class Projectile:
    """Represents a projectile fired from a tank in the battle game."""
    
    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0) -> None:
        """
        Initialize a projectile with position and direction.
        
        Args:
            x: X coordinate of the projectile's position
            y: Y coordinate of the projectile's position
            direction: Direction the projectile is moving in degrees
        """
        self._x: float = x
        self._y: float = y
        self._direction: float = direction
        self._speed: float = 5.0  # Units per tick
    
    def move(self) -> None:
        """
        Move the projectile forward based on its direction and speed.
        
        This method updates the projectile's position based on its current 
        direction and speed.
        """
        # Move the projectile in its current direction
        self._x += self._speed * cos(radians(self._direction))
        self._y += self._speed * sin(radians(self._direction))
    
    def interact(self) -> None:
        """
        Handle interactions of the projectile with the environment.
        
        This method can be extended to handle various interactions like 
        hitting walls, terrain, or other objects.
        """
        # Placeholder for interaction logic
        # In a full implementation, this might check boundaries or obstacles
        pass
    
    def get_position(self) -> tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            tuple[float, float]: The (x, y) coordinates of the projectile.
        """
        return (self._x, self._y)
    
    def get_direction(self) -> float:
        """
        Get the current direction of the projectile.
        
        Returns:
            float: The direction the projectile is moving in degrees.
        """
        return self._direction
    
    def is_off_screen(self, screen_width: float = 100.0, screen_height: float = 100.0) -> bool:
        """
        Check if the projectile is off the visible screen area.
        
        Args:
            screen_width: Width of the screen area
            screen_height: Height of the screen area
            
        Returns:
            bool: True if the projectile is outside the screen bounds, False otherwise.
        """
        return (self._x < 0 or self._x > screen_width or 
                self._y < 0 or self._y > screen_height)