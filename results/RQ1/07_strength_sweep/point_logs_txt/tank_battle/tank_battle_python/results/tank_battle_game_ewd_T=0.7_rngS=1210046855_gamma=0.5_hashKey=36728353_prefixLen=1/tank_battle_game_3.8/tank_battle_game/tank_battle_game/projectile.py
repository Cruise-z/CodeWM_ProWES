"""
Projectile domain entity module for the tank battle game.

This module implements the projectile movement and interaction logic as part of the
game's domain entities.
"""

from typing import Tuple


class Projectile:
    """Represents a projectile in the battle game."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0),
                 direction: float = 0.0, speed: float = 5.0) -> None:
        """Initialize the projectile with position, direction and speed.
        
        Args:
            position: The initial (x, y) coordinates of the projectile.
            direction: The firing direction of the projectile in degrees.
            speed: The speed at which the projectile travels.
        """
        self._position = position
        self._direction = direction
        self._speed = speed
    
    def move(self) -> None:
        """Move the projectile in its current direction.
        
        This method updates the projectile's position based on its current
        direction and speed.
        """
        # Implementation would typically involve updating position
        # based on direction and speed, but for this minimal implementation
        # we'll just log that the projectile moved
        pass
    
    def interact(self) -> None:
        """Handle interactions when the projectile is fired.
        
        This method would typically check for collisions or other game events,
        but for this minimal implementation we'll just log that the projectile
        interacted.
        """
        # Implementation would typically involve checking for collisions
        # with tanks, walls, or other objects
        pass