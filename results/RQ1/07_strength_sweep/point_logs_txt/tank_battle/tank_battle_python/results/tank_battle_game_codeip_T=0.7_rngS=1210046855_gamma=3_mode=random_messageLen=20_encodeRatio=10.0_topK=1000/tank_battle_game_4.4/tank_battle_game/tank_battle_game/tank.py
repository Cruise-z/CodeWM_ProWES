"""
Tank entity module for the tank battle game.

This module implements the Tank class with movement and firing capabilities.
"""

from typing import Optional
from .projectile import Projectile


class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""

    def __init__(self) -> None:
        """Initialize the tank with default position and state."""
        self._x: float = 0.0
        self._y: float = 0.0
        self._can_fire_flag: bool = True

    def move(self) -> None:
        """
        Move the tank in the game world.
        
        This method updates the tank's position based on its current state.
        In a real implementation, this would include logic for movement controls.
        """
        # Simple movement logic - in a real game this would be more complex
        self._x += 1.0
        self._y += 1.0

    def can_fire(self) -> bool:
        """
        Check if the tank is allowed to fire a projectile.
        
        Returns:
            bool: True if the tank can fire, False otherwise.
        """
        return self._can_fire_flag

    def fire(self) -> Optional[Projectile]:
        """
        Fire a projectile from the tank.
        
        Returns:
            Optional[Projectile]: A new projectile instance if firing is successful,
                                 None otherwise.
        """
        if not self.can_fire():
            return None
            
        # Create and return a new projectile at the tank's position
        projectile = Projectile(self._x, self._y)
        
        # Reset fire capability after firing
        self._can_fire_flag = False
        
        return projectile