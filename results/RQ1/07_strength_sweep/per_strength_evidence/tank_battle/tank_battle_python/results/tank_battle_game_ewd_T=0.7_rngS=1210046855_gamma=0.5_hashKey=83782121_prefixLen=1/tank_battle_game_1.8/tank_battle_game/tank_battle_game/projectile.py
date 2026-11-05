"""
Projectile domain entity module for the tank battle game.

This module implements the Projectile class which handles projectile
movement and interaction behaviors according to the game's domain rules.
"""

from typing import Tuple


class Projectile:
    """Represents a projectile entity in the game with movement and interaction capabilities."""
    
    def __init__(self, x: float, y: float) -> None:
        """
        Initialize a new projectile instance.
        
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
        Move the projectile according to game rules.
        
        This method updates the projectile's position based on its speed
        and direction. For simplicity, we assume movement along the x-axis.
        """
        if self._active:
            # Move projectile forward (simplified movement logic)
            self._x += self._speed
            
    def interact(self) -> None:
        """
        Handle interactions of the projectile with game elements.
        
        This method would contain logic for what happens when a projectile
        interacts with targets, environment, etc. For now, we just mark it as inactive
        after interaction.
        """
        # In a more complete implementation, this would check for collisions
        # and handle hit effects
        self._active = False
        
    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            Tuple[float, float]: The (x, y) coordinates of the projectile.
        """
        return (self._x, self._y)
        
    def is_active(self) -> bool:
        """
        Check if the projectile is still active.
        
        Returns:
            bool: True if the projectile is active, False otherwise.
        """
        return self._active