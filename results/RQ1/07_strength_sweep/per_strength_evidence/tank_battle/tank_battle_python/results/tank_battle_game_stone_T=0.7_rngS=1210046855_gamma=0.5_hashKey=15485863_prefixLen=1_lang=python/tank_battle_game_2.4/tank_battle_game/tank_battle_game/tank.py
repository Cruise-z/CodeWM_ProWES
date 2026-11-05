"""
Tank domain entity module for the tank battle game.

This module implements the Tank class with movement and firing capabilities.
"""

from typing import Optional
from tank_battle_game.projectile import Projectile


class Tank:
    """Represents a tank in the battle game."""
    
    def __init__(self, x: float = 0.0, y: float = 0.0) -> None:
        """
        Initialize a tank with optional starting position.
        
        Args:
            x: Initial x-coordinate of the tank
            y: Initial y-coordinate of the tank
        """
        self._x: float = x
        self._y: float = y
    
    def move(self, dx: float = 0.0, dy: float = 0.0) -> None:
        """
        Move the tank by the specified delta coordinates.
        
        Args:
            dx: Change in x-coordinate
            dy: Change in y-coordinate
        """
        self._x += dx
        self._y += dy
    
    def fire(self) -> Optional[Projectile]:
        """
        Fire a projectile from the tank.
        
        Returns:
            A new Projectile object if successful, None otherwise
        """
        # Create and return a new projectile at the tank's current position
        return Projectile(self._x, self._y)