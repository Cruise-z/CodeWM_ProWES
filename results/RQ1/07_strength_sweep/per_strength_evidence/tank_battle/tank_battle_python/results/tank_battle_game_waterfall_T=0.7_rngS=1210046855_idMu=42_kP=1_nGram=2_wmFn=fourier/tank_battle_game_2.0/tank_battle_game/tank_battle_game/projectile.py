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
        self.x: float = x
        self.y: float = y
        self.speed: float = speed
        self._active: bool = True
    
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
        Handle interaction of the projectile with environment or entities.
        
        Args:
            tank (Optional[Tank]): The tank that fired this projectile.
        """
        # In a more complex implementation, this could handle
        # interactions with walls, obstacles, or other tanks
        # For now, we just mark it as inactive when it moves too far
        if abs(self.x) > 1000 or abs(self.y) > 1000:
            self._active = False
    
    def is_active(self) -> bool:
        """
        Check if the projectile is still active.
        
        Returns:
            bool: True if the projectile is active, False otherwise.
        """
        return self._active