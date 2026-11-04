"""
Projectile movement and interaction module for the tank battle game.

This module implements the projectile movement and interaction logic
as part of the game's domain entities.
"""

from typing import Optional


class Projectile:
    """Represents a projectile in the battle game."""
    
    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0, speed: float = 1.0) -> None:
        """
        Initialize a projectile with position, direction, and speed.
        
        Args:
            x: X coordinate of the projectile's position
            y: Y coordinate of the projectile's position
            direction: Direction the projectile is moving in degrees
            speed: Speed of the projectile movement
        """
        self.x = x
        self.y = y
        self.direction = direction
        self.speed = speed
    
    def move(self, distance: float = 1.0) -> None:
        """
        Move the projectile forward in its current direction.
        
        Args:
            distance: Distance to move forward
        """
        # Simple movement implementation - in a real game this would involve
        # trigonometric calculations based on direction
        self.x += distance * 0.1
        self.y += distance * 0.1
    
    def interact(self) -> Optional[bool]:
        """
        Handle interaction of the projectile with the environment.
        
        Returns:
            True if successful, None otherwise
        """
        # In a more complex implementation, this would handle
        # interactions like hitting targets, terrain, etc.
        return True