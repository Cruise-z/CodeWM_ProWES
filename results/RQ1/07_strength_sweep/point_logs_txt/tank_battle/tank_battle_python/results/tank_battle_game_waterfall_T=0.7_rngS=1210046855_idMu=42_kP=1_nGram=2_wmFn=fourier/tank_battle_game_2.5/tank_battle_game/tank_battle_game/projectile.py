"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interaction logic.
"""

from typing import Optional
from tank_battle_game.tank import Tank


class Projectile:
    """Represents a projectile fired from a tank in the battle game."""
    
    def __init__(self, x: float, y: float, direction: float) -> None:
        """
        Initialize the projectile with position and direction.
        
        Args:
            x (float): Initial x coordinate of the projectile.
            y (float): Initial y coordinate of the projectile.
            direction (float): Direction of travel (radians).
        """
        self._x: float = x
        self._y: float = y
        self._direction: float = direction
        self._speed: float = 2.0
        
    def move(self) -> None:
        """
        Move the projectile in its current direction.
        
        Updates the projectile's position based on its speed and direction.
        """
        # Move the projectile forward in its current direction
        self._x += self._speed * self._direction
        self._y += self._speed * self._direction
        
    def interact(self) -> None:
        """
        Handle interaction when the projectile collides with something.
        
        In a real implementation, this might trigger explosions, damage, etc.
        For now, it simply marks the projectile as inactive.
        """
        # Placeholder for interaction logic
        # Could include damage calculation, explosion effects, etc.
        pass
        
    def get_position(self) -> tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            tuple[float, float]: The (x, y) coordinates of the projectile.
        """
        return (self._x, self._y)
        
    def is_active(self) -> bool:
        """
        Check if the projectile is still active.
        
        Returns:
            bool: True if the projectile is active, False otherwise.
        """
        # For simplicity, we'll assume projectiles are active until they go off-screen
        # In a real implementation, this might check for boundaries or lifetime
        return True