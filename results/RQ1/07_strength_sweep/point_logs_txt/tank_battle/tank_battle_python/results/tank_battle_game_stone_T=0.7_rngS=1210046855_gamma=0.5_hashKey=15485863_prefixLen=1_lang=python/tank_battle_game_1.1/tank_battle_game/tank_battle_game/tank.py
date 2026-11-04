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
        Move the tank forward in its current direction.
        
        Args:
            distance: Distance to move forward
        """
        # Simplified movement logic - in a real game this would involve
        # trigonometric calculations and possibly physics
        x, y = self._position
        # Move along the direction vector (simplified)
        self._position = (x + distance * 0.1, y + distance * 0.1)
    
    def fire(self) -> bool:
        """
        Fire a projectile from the tank.
        
        Returns:
            bool: True if successful, False otherwise
        """
        # Simplified firing logic
        # In a real implementation this would create a projectile object
        return True
    
    @property
    def position(self) -> Tuple[float, float]:
        """
        Get the current position of the tank.
        
        Returns:
            The tank's position as (x, y) tuple
        """
        return self._position
    
    @property
    def direction(self) -> float:
        """
        Get the current direction of the tank.
        
        Returns:
            The tank's direction in degrees
        """
        return self._direction