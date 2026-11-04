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
        # Simple movement logic - in a real implementation this would involve
        # trigonometric calculations based on direction
        self._x += distance * 0.1  # Simplified movement calculation
        self._y += distance * 0.1  # Simplified movement calculation
        
    def fire(self) -> Optional[Projectile]:
        """
        Fire a projectile from the tank.
        
        Returns:
            Projectile: A new projectile instance or None if unable to fire
        """
        # Create and return a new projectile at the tank's position
        # with the same direction as the tank
        return Projectile(
            x=self._x,
            y=self._y,
            direction=self._direction
        )
        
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
        
    @direction.setter
    def direction(self, value: float) -> None:
        """
        Set the tank's facing direction.
        
        Args:
            value: New direction in degrees
        """
        self._direction = value