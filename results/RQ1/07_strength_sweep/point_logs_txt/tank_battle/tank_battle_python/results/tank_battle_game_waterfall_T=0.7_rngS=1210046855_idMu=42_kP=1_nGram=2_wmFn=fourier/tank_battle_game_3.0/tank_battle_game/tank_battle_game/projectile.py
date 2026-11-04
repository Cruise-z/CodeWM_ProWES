"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement
and interaction logic.
"""

from typing import Optional
from tank_battle_game.tank import Tank


class Projectile:
    """
    Represents a projectile in the battle game.
    
    This class encapsulates the behavior of a projectile including movement
    and interaction with other game objects.
    """
    
    def __init__(self, x: float, y: float) -> None:
        """
        Initialize the projectile with position.
        
        Args:
            x (float): Initial x coordinate of the projectile.
            y (float): Initial y coordinate of the projectile.
        """
        self.x: float = x
        self.y: float = y
        self.speed: float = 5.0
    
    def move(self) -> None:
        """
        Move the projectile forward based on its speed.
        
        Updates the projectile's position according to its movement logic.
        """
        # Simple movement logic - moves forward (assuming direction is positive Y)
        self.y += self.speed
    
    def interact(self) -> None:
        """
        Handle interaction of the projectile with game elements.
        
        This method can be extended to handle various interactions like
        hitting walls, enemies, etc.
        """
        # Placeholder for interaction logic
        # Could include checking boundaries, hitting targets, etc.
        pass
    
    def is_off_screen(self, screen_height: int = 600) -> bool:
        """
        Check if the projectile is off the screen.
        
        Args:
            screen_height (int): Height of the game screen.
            
        Returns:
            bool: True if the projectile is off-screen, False otherwise.
        """
        return self.y > screen_height or self.y < 0
    
    def get_position(self) -> tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            tuple[float, float]: A tuple containing (x, y) coordinates.
        """
        return (self.x, self.y)