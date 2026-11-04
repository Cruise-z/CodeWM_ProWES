"""
Projectile domain entity module for the tank battle game.

This module implements the projectile movement and interaction behaviors
as specified in the game's domain model.
"""

from typing import Optional


class Projectile:
    """Represents a projectile in the battle game with movement and interaction capabilities."""
    
    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0, speed: float = 5.0) -> None:
        """
        Initialize a projectile with position, direction, and speed.
        
        Args:
            x: X coordinate of the projectile's position (default: 0.0)
            y: Y coordinate of the projectile's position (default: 0.0)
            direction: Direction the projectile is moving in degrees (default: 0.0)
            speed: Speed of the projectile movement (default: 5.0)
        """
        self._x = x
        self._y = y
        self._direction = direction
        self._speed = speed
    
    def move(self, distance: float = 1.0) -> None:
        """
        Move the projectile forward in its current direction.
        
        Args:
            distance: Distance to move forward (default: 1.0)
        """
        # In a real implementation, this would calculate new position
        # based on direction, speed, and distance
        pass
    
    def interact(self) -> Optional[bool]:
        """
        Interact with the environment or other game objects.
        
        Returns:
            True if interaction was successful, None otherwise.
        """
        # In a real implementation, this might handle terrain interaction,
        # destruction of targets, etc.
        return True