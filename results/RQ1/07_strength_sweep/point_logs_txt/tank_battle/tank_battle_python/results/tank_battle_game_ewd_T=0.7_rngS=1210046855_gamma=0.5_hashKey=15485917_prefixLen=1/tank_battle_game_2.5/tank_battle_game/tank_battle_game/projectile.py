"""
Projectile entity module for the tank battle game.

This module defines the Projectile class responsible for projectile movement and interaction behaviors.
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
        self.direction: float = 0.0  # In degrees
        self.speed: float = 10.0
        self.active: bool = False
    
    def move(self) -> None:
        """
        Move the projectile based on its current direction and speed.
        
        Updates the projectile's position according to its movement parameters.
        """
        # Simplified movement logic
        self.x += self.speed * 0.1 * self.direction
        self.y += self.speed * 0.1 * self.direction
    
    def interact(self) -> Optional[bool]:
        """
        Handle interaction of the projectile with the environment.
        
        Returns:
            Optional[bool]: True if interaction occurred, None otherwise.
        """
        # Simplified interaction logic
        if self.active:
            print("Projectile interacting with environment...")
            return True
        return None