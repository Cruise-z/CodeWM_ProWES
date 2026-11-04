"""
Projectile domain entity module for the tank battle game.

This module implements the Projectile class with movement and interaction capabilities.
"""

from typing import Optional
from tank_battle_game.tank import Tank


class Projectile:
    """Represents a projectile fired from a tank in the battle game."""
    
    def __init__(self, x: float = 0.0, y: float = 0.0) -> None:
        """
        Initialize a projectile with starting position.
        
        Args:
            x (float): Initial x-coordinate of the projectile. Defaults to 0.0.
            y (float): Initial y-coordinate of the projectile. Defaults to 0.0.
        """
        self.x: float = x
        self.y: float = y
        self.speed: float = 10.0
        self.active: bool = True
        
    def move(self) -> None:
        """
        Move the projectile forward.
        
        The projectile moves upward (positive y-direction) at its speed.
        """
        self.y += self.speed
        
    def interact(self) -> None:
        """
        Handle interactions of the projectile with the environment.
        
        This method could be extended to handle terrain interactions,
        or other environmental effects.
        """
        # For now, we just check if the projectile is out of bounds
        # and mark it as inactive if so
        if self.y > 1000.0:  # Assuming 1000 is the upper boundary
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