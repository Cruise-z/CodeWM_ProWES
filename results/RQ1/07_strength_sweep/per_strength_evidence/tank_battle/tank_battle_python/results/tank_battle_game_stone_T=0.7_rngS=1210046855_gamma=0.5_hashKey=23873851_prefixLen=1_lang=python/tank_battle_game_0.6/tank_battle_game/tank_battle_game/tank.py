"""
Tank entity module for the tank battle game.

This module defines the Tank class which handles tank movement and firing logic.
"""

from typing import Tuple


class Tank:
    """Represents a tank in the battle game."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0)) -> None:
        """
        Initialize the tank with a position.
        
        Args:
            position: Initial position of the tank as (x, y) tuple.
        """
        self._position = position
        self._health = 100
    
    def move(self) -> None:
        """
        Move the tank.
        
        This method would contain the logic for moving the tank
        based on player input or AI decisions.
        """
        # Placeholder for movement logic
        pass
    
    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        This method would contain the logic for firing a projectile
        from the tank's current position and direction.
        """
        # Placeholder for firing logic
        pass
    
    @property
    def position(self) -> Tuple[float, float]:
        """
        Get the current position of the tank.
        
        Returns:
            The tank's position as (x, y) tuple.
        """
        return self._position
    
    @property
    def health(self) -> int:
        """
        Get the current health of the tank.
        
        Returns:
            The tank's health points.
        """
        return self._health