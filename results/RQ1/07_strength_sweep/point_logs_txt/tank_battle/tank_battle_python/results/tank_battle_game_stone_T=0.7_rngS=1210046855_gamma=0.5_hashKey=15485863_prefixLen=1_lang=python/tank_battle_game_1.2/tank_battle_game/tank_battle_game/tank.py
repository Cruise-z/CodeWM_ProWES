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
            distance: Distance to move (positive = forward, negative = backward)
        """
        # Simple movement logic - in a real game this would involve
        # trigonometric calculations based on direction
        x, y = self._position
        # For simplicity, we'll assume movement along x-axis
        self._position = (x + distance, y)
    
    def fire(self) -> bool:
        """
        Fire a projectile from the tank.
        
        Returns:
            bool: True if firing was successful, False otherwise
        """
        # In a real implementation, this would create a projectile
        # and return whether it was successfully fired
        return True