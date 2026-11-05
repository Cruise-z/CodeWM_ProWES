"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interaction logic.
"""

from typing import Optional
from tank_battle_game.tank import Tank


class Projectile:
    """Represents a projectile in the battle game."""
    
    def __init__(self, x: float, y: float) -> None:
        """
        Initialize the projectile with position.
        
        Args:
            x (float): Initial x coordinate of the projectile.
            y (float): Initial y coordinate of the projectile.
        """
        self._x: float = x
        self._y: float = y
        self._speed: float = 5.0
        self._active: bool = True
        
    def move(self) -> None:
        """
        Move the projectile forward.
        
        Updates the projectile's position based on its speed and direction.
        """
        # Simple movement logic - moving forward in the current direction
        self._x += self._speed
        
    def interact(self) -> None:
        """
        Handle projectile interaction.
        
        This method could handle interactions with environment or other objects.
        For now, it just deactivates the projectile after some time.
        """
        # Simple interaction logic - deactivate after moving a certain distance
        if self._x > 100.0:
            self._active = False
            
    def get_position(self) -> tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            tuple[float, float]: The x and y coordinates of the projectile.
        """
        return (self._x, self._y)
        
    def is_active(self) -> bool:
        """
        Check if the projectile is still active.
        
        Returns:
            bool: True if the projectile is active, False otherwise.
        """
        return self._active