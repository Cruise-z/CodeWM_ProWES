"""
Projectile domain entity module for the tank battle game.

This module implements the Projectile class which handles projectile movement
and interaction with the game environment.
"""

from typing import Tuple


class Projectile:
    """Represents a projectile in the battle game."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0),
                 direction: float = 0.0, speed: float = 1.0) -> None:
        """
        Initialize a projectile with position, direction, and speed.
        
        Args:
            position: The (x, y) coordinates of the projectile's position.
            direction: The direction the projectile is moving in degrees.
            speed: The speed of the projectile.
        """
        self._position = position
        self._direction = direction
        self._speed = speed
    
    def move(self) -> None:
        """
        Move the projectile forward based on its direction and speed.
        
        This method updates the projectile's position according to its
        current direction and speed.
        """
        # In a more complete implementation, this would update position
        # based on direction, speed, and time delta
        pass
    
    def interact(self) -> None:
        """
        Handle interactions with the game environment.
        
        This method would typically check for collisions with walls,
        other objects, or trigger effects when interacting with the environment.
        """
        # In a more complete implementation, this would handle
        # interactions such as hitting walls or other objects
        pass
    
    @property
    def position(self) -> Tuple[float, float]:
        """
        Get the projectile's current position.
        
        Returns:
            The (x, y) coordinates of the projectile's position.
        """
        return self._position
    
    @property
    def direction(self) -> float:
        """
        Get the projectile's current direction.
        
        Returns:
            The direction the projectile is moving in degrees.
        """
        return self._direction
    
    @property
    def speed(self) -> float:
        """
        Get the projectile's speed.
        
        Returns:
            The speed of the projectile.
        """
        return self._speed