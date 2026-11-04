"""
Projectile movement and interaction module for the tank battle game.

This module implements the Projectile class which handles projectile
movement and interaction behaviors within the game.
"""

from typing import Optional
from tank_battle_game.tank import Tank


class Projectile:
    """Represents a projectile fired from a tank in the battle game."""
    
    def __init__(self, x: float, y: float) -> None:
        """
        Initialize the projectile with starting position.
        
        Args:
            x: Initial x-coordinate of the projectile
            y: Initial y-coordinate of the projectile
        """
        self._x: float = x
        self._y: float = y
        self._destroyed: bool = False
        
    def move(self) -> None:
        """
        Move the projectile in the game world.
        
        This method updates the projectile's position based on its movement logic.
        For this implementation, we'll simulate basic forward movement.
        """
        # Simulate moving the projectile forward
        self._y += 2.0
        
    def interact(self) -> None:
        """
        Interact with the environment (e.g., hit targets).
        
        This method handles what happens when the projectile interacts
        with objects in the game world.
        """
        # Simulate hitting a target or reaching end of screen
        if self._y > 100.0:  # Simple boundary check
            self._destroyed = True
            
    def is_destroyed(self) -> bool:
        """
        Check if the projectile has been destroyed.
        
        Returns:
            bool: True if the projectile is destroyed, False otherwise.
        """
        return self._destroyed
        
    def get_position(self) -> tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            tuple[float, float]: The (x, y) position of the projectile.
        """
        return (self._x, self._y)
        
    def get_destroyed(self) -> bool:
        """
        Get the destroyed status of the projectile.
        
        Returns:
            bool: True if the projectile is destroyed, False otherwise.
        """
        return self._destroyed