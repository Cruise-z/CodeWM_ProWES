"""
Projectile movement and interaction module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interactions.
"""

from typing import Tuple, Optional
from tank_battle_game.collision import Collision


class Projectile:
    """Represents a projectile in the battle game with movement and interaction capabilities."""
    
    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0, speed: float = 1.0) -> None:
        """Initialize a projectile with position, direction, and speed.
        
        Args:
            x: X-coordinate of the projectile's position
            y: Y-coordinate of the projectile's position
            direction: Direction the projectile is moving in degrees
            speed: Speed of the projectile movement
        """
        self._x = x
        self._y = y
        self._direction = direction
        self._speed = speed
        self._is_active = True
    
    def move(self) -> None:
        """Move the projectile forward based on its direction and speed."""
        # Simplified movement logic - in a real game this would involve
        # trigonometric calculations based on direction
        self._x += self._speed * 0.1
        self._y += self._speed * 0.1
    
    def interact(self, collision_detector: Collision) -> Optional[Tuple[float, float]]:
        """Handle interaction with other game objects.
        
        Args:
            collision_detector: Instance of Collision class for detecting collisions
            
        Returns:
            Coordinates where interaction occurred, or None if no interaction
        """
        # In a more complex implementation, this would check for collisions
        # with tanks, obstacles, etc. and handle the appropriate responses
        return None
    
    @property
    def position(self) -> Tuple[float, float]:
        """Get the current position of the projectile.
        
        Returns:
            Tuple containing (x, y) coordinates
        """
        return (self._x, self._y)
    
    @property
    def is_active(self) -> bool:
        """Check if the projectile is still active.
        
        Returns:
            True if projectile is active, False otherwise
        """
        return self._is_active
    
    @is_active.setter
    def is_active(self, value: bool) -> None:
        """Set the active status of the projectile.
        
        Args:
            value: New active status
        """
        self._is_active = value