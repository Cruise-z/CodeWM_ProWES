"""
Tank entity module for the tank battle game.

This module defines the Tank class which handles tank movement and firing behavior.
"""

from typing import Tuple, Optional


class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""
    
    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0) -> None:
        """Initialize a tank with position and direction.
        
        Args:
            x: X-coordinate of the tank's position
            y: Y-coordinate of the tank's position
            direction: Direction the tank is facing in degrees
        """
        self._x = x
        self._y = y
        self._direction = direction
    
    def move(self, distance: float) -> None:
        """Move the tank forward or backward.
        
        Args:
            distance: Distance to move (positive = forward, negative = backward)
        """
        # Simplified movement logic - in a real game this would involve
        # trigonometric calculations based on direction
        self._x += distance * 0.1
        self._y += distance * 0.1
    
    def fire(self) -> Optional[Tuple[float, float]]:
        """Fire a projectile from the tank.
        
        Returns:
            Coordinates of the fired projectile, or None if unable to fire
        """
        # In a more complex implementation, this would create a projectile object
        # and return its initial position
        return (self._x, self._y)
    
    @property
    def position(self) -> Tuple[float, float]:
        """Get the current position of the tank.
        
        Returns:
            Tuple containing (x, y) coordinates
        """
        return (self._x, self._y)
    
    @property
    def direction(self) -> float:
        """Get the current direction of the tank.
        
        Returns:
            Direction in degrees
        """
        return self._direction
    
    @direction.setter
    def direction(self, value: float) -> None:
        """Set the direction of the tank.
        
        Args:
            value: New direction in degrees
        """
        self._direction = value