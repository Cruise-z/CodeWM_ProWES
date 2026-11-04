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
        self.active: bool = True
    
    def move(self) -> None:
        """
        Move the projectile forward.
        
        Updates the projectile's position based on its movement logic.
        """
        # Simple movement logic - moves forward in current direction
        self.x += self.speed
    
    def interact(self) -> None:
        """
        Handle interaction of the projectile with game elements.
        
        This method could be extended to handle various interactions
        like hitting walls, enemies, etc.
        """
        # For now, just mark as inactive when it moves too far
        if self.x > 100.0:  # Assuming game world width is 100 units
            self.active = False
    
    def is_active(self) -> bool:
        """
        Check if the projectile is still active.
        
        Returns:
            bool: True if the projectile is active, False otherwise.
        """
        return self.active
    
    def get_position(self) -> tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            tuple[float, float]: The (x, y) position of the projectile.
        """
        return (self.x, self.y)