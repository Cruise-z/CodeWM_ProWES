"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement
and interaction logic.
"""

from typing import Optional
from tank_battle_game.tank import Tank


class Projectile:
    """Represents a projectile entity in the battle game."""
    
    def __init__(self, x: float = 0.0, y: float = 0.0, speed: float = 5.0) -> None:
        """Initialize a projectile with position and speed.
        
        Args:
            x: Initial x-coordinate of the projectile
            y: Initial y-coordinate of the projectile
            speed: Speed of the projectile movement
        """
        self._x: float = x
        self._y: float = y
        self._speed: float = speed
        self._active: bool = True
        
    def move(self, dx: float = 0.0, dy: float = 1.0) -> None:
        """Move the projectile by the given delta values.
        
        Args:
            dx: Change in x-coordinate
            dy: Change in y-coordinate
        """
        self._x += dx * self._speed
        self._y += dy * self._speed
        
    def interact(self, tank: Tank) -> bool:
        """Interact with a tank (e.g., cause damage).
        
        Args:
            tank: Tank to interact with
            
        Returns:
            True if interaction was successful, False otherwise
        """
        # For simplicity, we'll just mark the projectile as inactive
        # In a more complex game, this might involve damage calculation
        self._active = False
        return True
        
    def get_position(self) -> tuple[float, float]:
        """Get the current position of the projectile.
        
        Returns:
            Tuple containing (x, y) coordinates
        """
        return (self._x, self._y)
        
    def is_active(self) -> bool:
        """Check if the projectile is still active.
        
        Returns:
            True if the projectile is active, False otherwise
        """
        return self._active
        
    def set_inactive(self) -> None:
        """Mark the projectile as inactive."""
        self._active = False