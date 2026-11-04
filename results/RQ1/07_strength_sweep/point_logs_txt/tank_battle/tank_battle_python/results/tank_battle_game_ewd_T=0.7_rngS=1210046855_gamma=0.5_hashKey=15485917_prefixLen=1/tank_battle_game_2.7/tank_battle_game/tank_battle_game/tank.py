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
    
    def move(self) -> None:
        """
        Move the tank forward in its current direction.
        
        Updates the tank's position based on its current direction and speed.
        """
        # Simplified movement logic
        # In a real implementation, this would include speed calculation
        # and boundary checking
        self.x += 1.0
        self.y += 1.0
    
    def fire(self) -> Optional[bool]:
        """
        Fire a projectile from the tank.
        
        Returns:
            Optional[bool]: True if projectile was fired, None otherwise.
        """
        # Simplified firing logic
        # In a real implementation, this would create a new projectile
        # and potentially check ammo or cooldown
        return True