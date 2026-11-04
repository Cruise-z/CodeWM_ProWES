"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interaction logic.
"""

from typing import Optional


class Projectile:
    """Represents a projectile in the battle game with movement and interaction capabilities."""
    
    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0, speed: float = 5.0) -> None:
        """
        Initialize a projectile with position, direction, and speed.
        
        Args:
            x: The x-coordinate of the projectile's position (default: 0.0)
            y: The y-coordinate of the projectile's position (default: 0.0)
            direction: The direction the projectile is traveling in degrees (default: 0.0)
            speed: The speed at which the projectile travels (default: 5.0)
        """
        self._x = x
        self._y = y
        self._direction = direction
        self._speed = speed
    
    def move(self) -> None:
        """
        Move the projectile based on its current direction and speed.
        
        This method updates the projectile's position according to its direction
        and speed.
        """
        # In a real implementation, this would update the projectile's position
        # based on its direction and speed
        pass
    
    def interact(self) -> Optional[bool]:
        """
        Handle interactions when the projectile is fired or hits something.
        
        Returns:
            bool: True if the projectile interacted successfully,
                  None if no interaction occurred.
        """
        # In a real implementation, this might handle collision detection,
        # damage calculation, or other interactions
        return True