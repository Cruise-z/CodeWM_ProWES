"""
Projectile domain entity module for the tank battle game.

This module implements the Projectile class with movement and interaction capabilities.
"""

from typing import Optional
from tank_battle_game.collision import Collision


class Projectile:
    """Represents a projectile fired from a tank in the battle game."""
    
    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0) -> None:
        """
        Initialize a projectile with position and direction.
        
        Args:
            x: X coordinate of the projectile's position
            y: Y coordinate of the projectile's position
            direction: Direction the projectile is moving in degrees
        """
        self._x: float = x
        self._y: float = y
        self._direction: float = direction
        self._active: bool = True
    
    def move(self) -> None:
        """
        Move the projectile forward.
        
        This method updates the projectile's position based on its current direction.
        """
        # Simple movement logic - in a real game this would be more complex
        # For now, we'll just increment the y position
        self._y += 1
    
    def interact(self) -> None:
        """
        Handle interactions with the environment.
        
        This method could be extended to handle terrain interactions,
        obstacles, etc.
        """
        # In a more complex game, this might check for collisions with
        # environment elements or trigger special effects
        pass
    
    def is_active(self) -> bool:
        """
        Check if the projectile is still active.
        
        Returns:
            bool: True if the projectile is active, False otherwise
        """
        return self._active
    
    def deactivate(self) -> None:
        """
        Deactivate the projectile.
        
        This marks the projectile as no longer active, typically after
        hitting something or going off-screen.
        """
        self._active = False