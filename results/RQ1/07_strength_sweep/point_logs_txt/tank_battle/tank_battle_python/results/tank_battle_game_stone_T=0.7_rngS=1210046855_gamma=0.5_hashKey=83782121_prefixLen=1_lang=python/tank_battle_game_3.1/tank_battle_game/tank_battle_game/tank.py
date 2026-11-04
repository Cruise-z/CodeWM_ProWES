"""
Tank domain entity module for the tank battle game.

This module implements the Tank class with movement and firing capabilities.
"""

from typing import Tuple


class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), direction: float = 0.0) -> None:
        """Initialize the tank with a position and direction.
        
        Args:
            position: The initial (x, y) coordinates of the tank.
            direction: The initial direction of the tank in degrees.
        """
        self._position = position
        self._direction = direction
    
    def move(self, distance: float = 1.0) -> None:
        """Move the tank forward in its current direction.
        
        Args:
            distance: The distance to move forward.
        """
        # Simple movement logic - in a real game this would involve trigonometry
        # to calculate new position based on direction
        x, y = self._position
        # For simplicity, assume moving right (positive x direction)
        # In practice, this would use trigonometric calculations
        self._position = (x + distance, y)
        print(f"Tank moved to position {self._position}")
    
    def fire(self) -> None:
        """Fire a projectile from the tank."""
        print("Tank fired a projectile")
        # In a more complete implementation, this would create a projectile
        # object and set its initial position and velocity based on tank's state