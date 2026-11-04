"""
Projectile entity module for the tank battle game.

This module defines the Projectile class responsible for projectile movement
and interaction behaviors.
"""

from typing import Optional


class Projectile:
    """Represents a projectile entity in the battle game."""
    
    def __init__(self) -> None:
        """
        Initialize the projectile with default properties.
        
        Sets up initial position, direction, and other projectile attributes.
        """
        self.x: float = 0.0
        self.y: float = 0.0
        self.direction: float = 0.0  # in degrees
        self.speed: float = 5.0
    
    def move(self) -> None:
        """
        Move the projectile forward in its current direction.
        
        Updates the projectile's position based on its current direction and speed.
        """
        # Simplified movement logic
        # In a real implementation, this would calculate new position
        # based on speed and direction
        self.x += self.speed
        self.y += self.speed
    
    def interact(self) -> Optional[bool]:
        """
        Handle interactions of the projectile with the environment.
        
        Returns:
            Optional[bool]: True if interaction occurred, None otherwise.
        """
        # Simplified interaction logic
        # In a real implementation, this might handle terrain effects,
        # destruction of objects, etc.
        return True