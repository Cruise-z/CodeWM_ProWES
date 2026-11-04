"""
Projectile entity module for the tank battle game.

This module implements the projectile entity with movement and interaction capabilities.
"""

from typing import Optional
from tank_battle_game.tank import Tank


class Projectile:
    """Represents a projectile entity in the battle game."""
    
    def __init__(self, x: float, y: float, direction: float) -> None:
        """
        Initialize the projectile with position and direction.
        
        Args:
            x (float): Initial x coordinate of the projectile.
            y (float): Initial y coordinate of the projectile.
            direction (float): Direction of travel (0.0 means forward).
        """
        self.x: float = x
        self.y: float = y
        self.direction: float = direction
        self.speed: float = 2.0
        
    def move(self) -> None:
        """
        Move the projectile based on its current direction and speed.
        
        This method updates the projectile's position based on its movement logic.
        """
        # Move the projectile forward in its current direction
        self.x += self.speed * self.direction
        
    def interact(self) -> None:
        """
        Handle interactions of the projectile with the game world.
        
        This method defines what happens when the projectile interacts
        with other game elements (e.g., walls, tanks, etc.).
        """
        # For now, just mark the projectile as inactive after moving
        # In a more complex implementation, this could check boundaries or hit detection
        pass
        
    def is_off_screen(self, screen_width: int, screen_height: int) -> bool:
        """
        Check if the projectile is off-screen.
        
        Args:
            screen_width (int): Width of the game screen.
            screen_height (int): Height of the game screen.
            
        Returns:
            bool: True if the projectile is off-screen, False otherwise.
        """
        return (self.x < 0 or self.x > screen_width or 
                self.y < 0 or self.y > screen_height)