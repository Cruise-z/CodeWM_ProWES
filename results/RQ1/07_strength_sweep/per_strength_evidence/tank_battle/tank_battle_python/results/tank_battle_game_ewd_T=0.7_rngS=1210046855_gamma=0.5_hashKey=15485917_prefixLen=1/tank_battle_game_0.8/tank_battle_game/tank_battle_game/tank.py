"""
Tank entity module for the tank battle game.

This module defines the Tank class which handles tank movement and firing logic.
"""

from typing import Optional
from tank_battle_game.projectile import Projectile


class Tank:
    """
    Tank entity class for the tank battle game.
    
    This class represents a tank with position, direction, and movement/firing capabilities.
    """

    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0) -> None:
        """
        Initialize a tank with position and direction.
        
        Args:
            x: X coordinate of the tank's position
            y: Y coordinate of the tank's position
            direction: Direction the tank is facing in degrees
        """
        self._x = x
        self._y = y
        self._direction = direction

    def move(self, distance: float = 1.0) -> None:
        """
        Move the tank forward in its current direction.
        
        Args:
            distance: Distance to move forward
        """
        # Simple movement logic - in a real game this would involve trigonometry
        # to calculate new position based on direction
        self._x += distance * 0.1  # Placeholder movement logic
        self._y += distance * 0.1  # Placeholder movement logic

    def fire(self, projectile: Projectile) -> Optional[Projectile]:
        """
        Fire a projectile from the tank.
        
        Args:
            projectile: The projectile to be fired
            
        Returns:
            The fired projectile or None if firing failed
        """
        # Set projectile position to tank's position
        projectile.set_position(self._x, self._y)
        # Set projectile direction to tank's direction
        projectile.set_direction(self._direction)
        # Activate the projectile
        projectile.activate()
        
        return projectile

    def get_position(self) -> tuple[float, float]:
        """
        Get the current position of the tank.
        
        Returns:
            Tuple of (x, y) coordinates
        """
        return (self._x, self._y)

    def set_position(self, x: float, y: float) -> None:
        """
        Set the position of the tank.
        
        Args:
            x: New X coordinate
            y: New Y coordinate
        """
        self._x = x
        self._y = y

    def get_direction(self) -> float:
        """
        Get the current direction of the tank.
        
        Returns:
            Direction in degrees
        """
        return self._direction

    def set_direction(self, direction: float) -> None:
        """
        Set the direction of the tank.
        
        Args:
            direction: New direction in degrees
        """
        self._direction = direction