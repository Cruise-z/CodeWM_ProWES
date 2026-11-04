"""
Tank entity module for the tank battle game.

This module defines the Tank class which handles tank movement and firing logic.
"""

from typing import Optional
from tank_battle_game.projectile import Projectile


class Tank:
    """Represents a tank in the battle game."""
    
    def __init__(self) -> None:
        """
        Initialize the tank with default position and properties.
        
        Sets up the tank's initial state including position and other attributes.
        """
        self._x: float = 0.0
        self._y: float = 0.0
        self._health: int = 100
        
    def move(self) -> None:
        """
        Move the tank.
        
        Updates the tank's position based on its movement logic.
        """
        # Simple movement logic - in a real game this would be more complex
        self._x += 1.0
        self._y += 1.0
        
    def fire(self) -> Optional[Projectile]:
        """
        Fire a projectile from the tank.
        
        Returns:
            Optional[Projectile]: A new projectile instance if fired, None otherwise.
        """
        # In a real implementation, this might check ammo or cooldown
        if self._health > 0:
            return Projectile(self._x, self._y)
        return None