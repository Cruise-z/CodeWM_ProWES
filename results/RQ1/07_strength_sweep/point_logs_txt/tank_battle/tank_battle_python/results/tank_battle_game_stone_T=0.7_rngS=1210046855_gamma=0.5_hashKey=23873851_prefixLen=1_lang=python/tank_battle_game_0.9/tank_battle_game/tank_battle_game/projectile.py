"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interaction logic.
"""

from typing import Tuple


class Projectile:
    """Represents a projectile in the battle game."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0),
                 direction: float = 0.0, speed: float = 1.0) -> None:
        """
        Initialize a projectile with position, direction, and speed.
        
        Args:
            position: Initial (x, y) coordinates of the projectile
            direction: Direction of travel in degrees
            speed: Speed of the projectile
        """
        self._position = position
        self._direction = direction
        self._speed = speed
    
    def move(self) -> None:
        """
        Move the projectile forward.
        
        Updates the projectile's position based on its direction and speed.
        """
        # In a real implementation, this would update the position
        # based on direction, speed, and time elapsed
        pass
    
    def interact(self) -> None:
        """
        Handle interactions of the projectile.
        
        This method would typically handle collisions or other interactions
        with game objects like tanks or obstacles.
        """
        # In a real implementation, this would check for collisions
        # and handle appropriate responses
        pass