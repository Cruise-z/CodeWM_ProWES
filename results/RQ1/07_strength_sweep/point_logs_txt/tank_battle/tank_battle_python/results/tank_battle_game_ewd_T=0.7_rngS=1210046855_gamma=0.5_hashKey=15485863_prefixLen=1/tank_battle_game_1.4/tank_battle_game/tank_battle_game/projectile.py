"""
Projectile movement and interaction module for the tank battle game.

This module implements the Projectile class which handles projectile movement
and interaction with game objects.
"""

from typing import Optional


class Projectile:
    """Represents a projectile in the battle game with movement and interaction capabilities."""
    
    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0, speed: float = 1.0) -> None:
        """
        Initialize a projectile with position, direction, and speed.
        
        Args:
            x: X coordinate of the projectile's position
            y: Y coordinate of the projectile's position
            direction: Direction the projectile is traveling in degrees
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
            distance: Distance to move forward (default: 1.0)
        """
        # Simple movement logic - in a real game this would involve trigonometry
        # and more complex physics
        self.x += distance * 0.1  # Move 10% of distance in x direction
        self.y += distance * 0.1  # Move 10% of distance in y direction
    
    def interact(self) -> Optional[bool]:
        """
        Interact with environment (e.g., hit targets).
        
        Returns:
            True if interaction was successful, None otherwise
        """
        # In a real implementation, this would check for collisions with targets
        # and handle hit effects
        # For now, we just return a success indicator
        return True