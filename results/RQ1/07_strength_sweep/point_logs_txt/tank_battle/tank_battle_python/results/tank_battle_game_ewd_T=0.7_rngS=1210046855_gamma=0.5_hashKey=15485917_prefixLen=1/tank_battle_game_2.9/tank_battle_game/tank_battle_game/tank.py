"""
Tank entity module for the tank battle game.

This module defines the Tank class responsible for tank movement and firing behaviors.
"""

from typing import Optional


class Tank:
    """Represents a tank entity in the battle game."""
    
    def __init__(self) -> None:
        """
        Initialize the tank with default properties.
        
        Sets up initial position, direction, and other tank attributes.
        """
        self.x: float = 0.0
        self.y: float = 0.0
        self.direction: float = 0.0  # in degrees
        self.speed: float = 5.0
    
    def move(self) -> None:
        """
        Move the tank based on its current direction and speed.
        
        Updates the tank's position according to its movement parameters.
        """
        # Simplified movement logic
        self.x += self.speed * 0.1  # Move along x-axis
        self.y += self.speed * 0.1  # Move along y-axis
    
    def fire(self) -> Optional[bool]:
        """
        Fire a projectile from the tank.
        
        Returns:
            Optional[bool]: True if projectile was fired, None otherwise.
        """
        # Simplified firing logic
        print("Tank fired a projectile!")
        return True