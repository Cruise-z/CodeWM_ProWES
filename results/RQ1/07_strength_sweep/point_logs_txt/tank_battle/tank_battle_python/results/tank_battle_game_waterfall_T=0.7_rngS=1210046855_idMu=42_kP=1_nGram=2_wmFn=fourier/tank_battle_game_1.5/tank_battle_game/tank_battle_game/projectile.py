"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement
and interaction logic.
"""

from typing import Optional
from tank_battle_game.tank import Tank


class Projectile:
    """Represents a projectile fired from a tank in the battle game."""
    
    def __init__(self, x: float = 0.0, y: float = 0.0, speed: float = 5.0) -> None:
        """
        Initialize a projectile with position and speed.
        
        Args:
            x (float): Initial x-coordinate of the projectile.
            y (float): Initial y-coordinate of the projectile.
            speed (float): Speed of the projectile movement.
        """
        self.x = x
        self.y = y
        self.speed = speed
        self.active = True
    
    def move(self, dx: float = 0.0, dy: float = 0.0) -> None:
        """
        Move the projectile by given deltas.
        
        Args:
            dx (float): Change in x-coordinate.
            dy (float): Change in y-coordinate.
        """
        self.x += dx * self.speed
        self.y += dy * self.speed
    
    def interact(self, tank: Optional[Tank] = None) -> None:
        """
        Handle interaction of the projectile with game elements.
        
        Args:
            tank (Optional[Tank]): The tank that fired this projectile.
        """
        # For now, just mark as inactive when interacting
        # In a more complex game, this could handle effects or triggers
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
            tuple[float, float]: A tuple containing (x, y) coordinates.
        """
        return (self.x, self.y)