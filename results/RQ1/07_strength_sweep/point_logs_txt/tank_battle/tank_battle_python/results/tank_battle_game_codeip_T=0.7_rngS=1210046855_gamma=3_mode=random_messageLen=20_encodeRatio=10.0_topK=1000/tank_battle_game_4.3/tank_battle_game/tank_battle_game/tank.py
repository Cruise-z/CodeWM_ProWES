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
        Initialize the tank with default properties.
        
        Sets up the tank's position, direction, and firing cooldown.
        """
        self._x: float = 0.0
        self._y: float = 0.0
        self._direction: float = 0.0
        self._cooldown: int = 0
    
    def move(self) -> None:
        """
        Move the tank in its current direction.
        
        This method updates the tank's position based on its direction and speed.
        """
        # Simple movement logic - in a real game this would be more complex
        self._x += 1.0 * self._direction
        self._y += 0.5 * self._direction
    
    def can_fire(self) -> bool:
        """
        Check if the tank can fire a projectile.
        
        Returns:
            bool: True if the tank can fire, False otherwise.
        """
        return self._cooldown <= 0
    
    def fire(self) -> Optional[Projectile]:
        """
        Fire a projectile from the tank.
        
        Returns:
            Optional[Projectile]: A new projectile instance if fired, None otherwise.
        """
        if not self.can_fire():
            return None
            
        # Reset cooldown
        self._cooldown = 10
        
        # Create and return a new projectile
        return Projectile(self._x, self._y, self._direction)
    
    def update_cooldown(self) -> None:
        """
        Update the tank's firing cooldown.
        
        Decrements the cooldown counter if it's greater than zero.
        """
        if self._cooldown > 0:
            self._cooldown -= 1