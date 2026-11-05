"""
Projectile domain entity module for the tank battle game.

This module implements the projectile entity with movement and interaction capabilities.
"""

from typing import Tuple


class Projectile:
    """Represents a projectile in the battle game with movement and interaction capabilities."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), direction: float = 0.0, speed: float = 5.0) -> None:
        """Initialize the projectile with position, direction, and speed.
        
        Args:
            position: The initial (x, y) coordinates of the projectile.
            direction: The firing direction of the projectile in degrees.
            speed: The speed at which the projectile moves.
        """
        self._position = position
        self._direction = direction
        self._speed = speed
    
    def move(self) -> None:
        """Move the projectile in its current direction.
        
        This method updates the projectile's position based on its direction
        and speed.
        """
        # In a real implementation, this would update position based on direction and speed
        pass
    
    def interact(self) -> None:
        """Handle interactions when the projectile is fired.
        
        This method would typically handle collisions or other interactions
        when the projectile is in play.
        """
        # In a real implementation, this would handle interactions
        pass