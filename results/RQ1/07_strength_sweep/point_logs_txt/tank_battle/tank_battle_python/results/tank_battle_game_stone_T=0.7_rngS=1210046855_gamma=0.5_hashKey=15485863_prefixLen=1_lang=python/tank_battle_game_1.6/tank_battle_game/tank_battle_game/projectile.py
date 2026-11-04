"""
Projectile movement and interaction module for the tank battle game.

This module implements the Projectile class which handles projectile movement
and interaction logic within the game.
"""

from typing import Optional


class Projectile:
    """Represents a projectile fired from a tank in the battle game."""
    
    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0) -> None:
        """
        Initialize a projectile with position, direction, and velocity.
        
        Args:
            x: X coordinate of the projectile's position
            y: Y coordinate of the projectile's position
            direction: Direction the projectile is moving in degrees
        """
        self.x = x
        self.y = y
        self.direction = direction
        self.speed = 2.0
    
    def move(self, distance: float = 1.0) -> None:
        """
        Move the projectile forward in its current direction.
        
        Args:
            distance: Distance to move forward
        """
        # Simple movement implementation - in a real game this would involve
        # trigonometric calculations based on direction
        self.x += distance * 0.1 * self.speed
        self.y += distance * 0.1 * self.speed
    
    def interact(self) -> Optional[bool]:
        """
        Handle interactions with the environment (e.g., hitting targets).
        
        Returns:
            True if interaction occurred, None otherwise
        """
        # In a more complex implementation, this would check for collisions
        # with targets or other objects and handle the interaction
        return True