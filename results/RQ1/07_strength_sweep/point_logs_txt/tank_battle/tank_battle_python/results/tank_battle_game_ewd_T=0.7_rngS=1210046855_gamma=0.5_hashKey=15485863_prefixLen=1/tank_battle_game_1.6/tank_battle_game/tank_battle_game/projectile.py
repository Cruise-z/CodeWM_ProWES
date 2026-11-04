"""
Projectile movement and interaction module for the tank battle game.

This module implements the Projectile class which handles projectile movement
and interactions with the game environment.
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
            direction: Direction the projectile is moving in degrees
            speed: Speed of the projectile movement
        """
        self.x = x
        self.y = y
        self.direction = direction
        self.speed = speed
    
    def move(self, distance: float = 1.0) -> None:
        """
        Move the projectile forward.
        
        Args:
            distance: Distance to move forward
        """
        # Simple movement logic - in a real game this would involve trigonometry
        # and more complex physics
        self.x += distance * 0.1  # Simplified movement
        self.y += distance * 0.1  # Simplified movement
    
    def interact(self) -> Optional[str]:
        """
        Interact with the environment (e.g., hit targets).
        
        Returns:
            A string describing the interaction result, or None if no interaction occurs.
        """
        # In a more complex implementation, this might check for collisions
        # with targets or obstacles and return appropriate results
        return "Projectile interacted with environment"