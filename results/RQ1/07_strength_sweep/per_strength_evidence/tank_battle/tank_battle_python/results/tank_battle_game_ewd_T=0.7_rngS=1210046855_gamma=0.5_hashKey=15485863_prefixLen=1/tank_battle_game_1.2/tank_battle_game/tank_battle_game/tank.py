"""
Tank entity module for the tank battle game.

This module defines the Tank class which handles tank movement and firing logic.
"""

from typing import Tuple


class Tank:
    """Represents a tank in the battle game."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), 
                 direction: float = 0.0) -> None:
        """
        Initialize a tank with position and direction.
        
        Args:
            position: Initial position of the tank as (x, y) tuple
            direction: Initial direction of the tank in degrees
        """
        self._position = position
        self._direction = direction
    
    def move(self, distance: float = 1.0) -> None:
        """
        Move the tank forward or backward.
        
        Args:
            distance: Distance to move (positive for forward, negative for backward)
        """
        # Simple movement logic - in a real game this would involve trigonometry
        # and potentially collision detection
        x, y = self._position
        # Move in the direction the tank is facing
        # For simplicity, we assume the tank moves along the x-axis
        self._position = (x + distance, y)
    
    def fire(self) -> bool:
        """
        Fire a projectile from the tank.
        
        Returns:
            bool: True if projectile was fired successfully, False otherwise
        """
        # In a real implementation, this would create a new projectile
        # and set its initial position and direction
        print("Tank fired a projectile!")
        return True
    
    @property
    def position(self) -> Tuple[float, float]:
        """
        Get the current position of the tank.
        
        Returns:
            Tuple[float, float]: Current (x, y) position
        """
        return self._position
    
    @property
    def direction(self) -> float:
        """
        Get the current direction of the tank.
        
        Returns:
            float: Current direction in degrees
        """
        return self._direction
    
    @direction.setter
    def direction(self, value: float) -> None:
        """
        Set the direction of the tank.
        
        Args:
            value: New direction in degrees
        """
        self._direction = value