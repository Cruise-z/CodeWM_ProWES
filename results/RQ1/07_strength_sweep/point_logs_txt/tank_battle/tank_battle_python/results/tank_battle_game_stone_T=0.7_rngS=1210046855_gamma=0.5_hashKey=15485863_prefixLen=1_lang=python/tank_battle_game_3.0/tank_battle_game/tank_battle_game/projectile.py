"""
Projectile domain entity module for the tank battle game.

This module implements the Projectile class with movement and interaction capabilities.
"""

from typing import Optional
from tank_battle_game.tank import Tank


class Projectile:
    """Represents a projectile fired from a tank in the battle game."""
    
    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0) -> None:
        """
        Initialize a projectile with position and direction.
        
        Args:
            x: X coordinate of the projectile's position
            y: Y coordinate of the projectile's position
            direction: Direction the projectile is moving in degrees
        """
        self.x: float = x
        self.y: float = y
        self.direction: float = direction
        self.speed: float = 2.0  # Speed of the projectile
        
    def move(self) -> None:
        """
        Move the projectile forward.
        
        This method updates the projectile's position based on its current direction
        and speed.
        """
        # Simple movement logic - moves forward based on direction
        # In a real implementation, this would involve trigonometric calculations
        self.x += self.speed
        
    def interact(self) -> None:
        """
        Handle projectile interactions with the environment.
        
        This method can be extended to handle wall collisions, terrain effects,
        or other environmental interactions.
        """
        # Placeholder for interaction logic
        # Could include checking boundaries, terrain effects, etc.
        pass
        
    def is_active(self) -> bool:
        """
        Check if the projectile is still active (within bounds).
        
        Returns:
            bool: True if projectile is active, False otherwise
        """
        # Simple boundary check - in a real game, this would be more complex
        return 0 <= self.x <= 100 and 0 <= self.y <= 100
        
    def get_position(self) -> tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            tuple[float, float]: The (x, y) position of the projectile
        """
        return (self.x, self.y)