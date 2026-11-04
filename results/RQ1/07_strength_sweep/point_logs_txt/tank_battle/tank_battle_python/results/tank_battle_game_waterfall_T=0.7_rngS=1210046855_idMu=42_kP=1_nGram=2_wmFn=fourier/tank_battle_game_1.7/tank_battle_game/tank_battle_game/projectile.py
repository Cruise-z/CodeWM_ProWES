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
            tank (Optional[Tank]): The tank that fired the projectile.
        """
        # For now, just mark as inactive when it moves beyond screen bounds
        # In a more complex implementation, this could check for collisions
        # or other interactions with game elements
        if self.x < 0 or self.x > 100 or self.y < 0 or self.y > 100:
            self.active = False