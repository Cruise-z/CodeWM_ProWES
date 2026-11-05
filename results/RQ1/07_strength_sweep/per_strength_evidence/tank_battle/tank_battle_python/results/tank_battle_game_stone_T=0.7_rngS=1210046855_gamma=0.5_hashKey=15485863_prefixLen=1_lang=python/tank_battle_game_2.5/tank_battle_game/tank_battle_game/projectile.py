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
        self.speed: float = 2.0
        
    def move(self) -> None:
        """
        Move the projectile forward based on its current direction.
        
        This method updates the projectile's position according to its direction
        and speed.
        """
        # Simple movement logic - in a real implementation this would be more complex
        # For now we just increment the y position (moving forward)
        self.y += self.speed
        
    def interact(self) -> None:
        """
        Handle projectile interactions with the environment.
        
        This method could be extended to handle things like terrain interaction,
        particle effects, or other environmental responses.
        """
        # Placeholder for interaction logic
        # In a real implementation this might check for boundaries or obstacles
        pass
        
    def is_off_screen(self, screen_height: float = 100.0) -> bool:
        """
        Check if the projectile is off the screen.
        
        Args:
            screen_height: The height of the game screen
            
        Returns:
            bool: True if the projectile is off-screen, False otherwise
        """
        return self.y > screen_height or self.y < 0.0
        
    def get_position(self) -> tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            tuple[float, float]: The (x, y) position of the projectile
        """
        return (self.x, self.y)