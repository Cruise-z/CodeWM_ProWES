"""
Projectile domain entity module for the tank battle game.

This module implements the projectile entity with movement and interaction capabilities.
"""

from typing import Tuple


class Projectile:
    """Represents a projectile fired from a tank in the battle game."""
    
    def __init__(self, x: float, y: float) -> None:
        """
        Initialize the projectile with starting position.
        
        Args:
            x (float): Initial x-coordinate of the projectile.
            y (float): Initial y-coordinate of the projectile.
        """
        self._x: float = x
        self._y: float = y
        self._speed: float = 5.0
    
    def move(self) -> None:
        """
        Move the projectile in the game world.
        
        This method updates the projectile's position based on its movement logic.
        """
        # Simple movement logic - in a real implementation this would be more complex
        self._x += self._speed
    
    def interact(self) -> None:
        """
        Handle interactions of the projectile with the environment.
        
        This method could handle wall collisions, terrain effects, etc.
        """
        # In a more complex implementation, this might check boundaries
        # or apply environmental effects
        pass
    
    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            Tuple[float, float]: The current (x, y) position of the projectile.
        """
        return (self._x, self._y)