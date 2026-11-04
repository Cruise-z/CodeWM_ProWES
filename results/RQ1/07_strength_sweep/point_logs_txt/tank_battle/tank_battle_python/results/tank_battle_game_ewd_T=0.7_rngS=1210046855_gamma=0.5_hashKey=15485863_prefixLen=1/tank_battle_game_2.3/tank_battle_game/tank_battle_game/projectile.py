"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement
and interaction with other game objects.
"""

from typing import Optional
from tank_battle_game.tank import Tank


class Projectile:
    """Represents a projectile fired from a tank."""
    
    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0) -> None:
        """
        Initialize a projectile with position and direction.
        
        Args:
            x: X coordinate of the projectile's position
            y: Y coordinate of the projectile's position
            direction: Direction the projectile is moving in degrees
        """
        self.x = x
        self.y = y
        self.direction = direction
        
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
        
    def interact(self, other_object: object) -> None:
        """
        Handle interaction with another game object.
        
        Args:
            other_object: The object that the projectile interacts with
        """
        # In a real implementation, this would handle what happens when
        # the projectile hits something (e.g., damage, destruction, etc.)
        # For now, we just log the interaction
        pass