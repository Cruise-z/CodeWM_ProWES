"""
Tank domain entity module for the tank battle game.

This module implements the Tank class which handles tank movement
and firing behaviors within the game.
"""

from typing import Optional
from tank_battle_game.projectile import Projectile


class Tank:
    """
    Tank domain entity representing a player-controlled vehicle.
    
    This class encapsulates the behavior of a tank including movement
    and firing capabilities.
    """
    
    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0) -> None:
        """
        Initialize a tank with position and direction.
        
        Args:
            x: Initial x-coordinate of the tank (default: 0.0)
            y: Initial y-coordinate of the tank (default: 0.0)
            direction: Initial facing direction in degrees (default: 0.0)
        """
        self._x: float = x
        self._y: float = y
        self._direction: float = direction
        
    def move(self, distance: float = 1.0) -> None:
        """
        Move the tank forward or backward.
        
        Args:
            distance: Distance to move (positive = forward, negative = backward)
        """
        # Simple movement implementation - in a real game this would involve
        # trigonometric calculations based on direction
        self._y += distance
        
    def fire(self) -> Optional[Projectile]:
        """
        Fire a projectile from the tank.
        
        Returns:
            Projectile: A new projectile instance if fired, otherwise None
        """
        # Create and return a new projectile at the tank's position
        # The projectile would be fired in the tank's direction
        return Projectile(self._x, self._y, self._direction)
        
    @property
    def x(self) -> float:
        """
        Get the tank's x-coordinate.
        
        Returns:
            float: Current x-coordinate
        """
        return self._x
        
    @property
    def y(self) -> float:
        """
        Get the tank's y-coordinate.
        
        Returns:
            float: Current y-coordinate
        """
        return self._y
        
    @property
    def direction(self) -> float:
        """
        Get the tank's facing direction.
        
        Returns:
            float: Current direction in degrees
        """
        return self._direction