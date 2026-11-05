"""
Projectile domain entity module for the tank battle game.

This module implements the Projectile class which handles projectile movement and interaction logic.
"""

from typing import Tuple


class Projectile:
    """Represents a projectile in the battle game with movement and interaction capabilities."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0),
                 direction: float = 0.0, speed: float = 5.0) -> None:
        """
        Initialize a projectile with optional starting position, direction, and speed.
        
        Args:
            position: The initial (x, y) coordinates of the projectile
            direction: The initial direction of the projectile in degrees
            speed: The speed at which the projectile moves
        """
        self._position = position
        self._direction = direction
        self._speed = speed
    
    def move(self) -> None:
        """
        Move the projectile forward in its current direction.
        
        This method updates the projectile's position based on its current direction
        and speed.
        """
        # In a real implementation, this would calculate new position
        # based on current position, direction, and speed
        pass
    
    def interact(self) -> None:
        """
        Handle interactions of the projectile with other game elements.
        
        This method would implement behaviors such as hitting targets,
        bouncing off obstacles, or disappearing after a certain time.
        """
        # In a real implementation, this would handle projectile interactions
        # such as collision with tanks, walls, or other objects
        pass