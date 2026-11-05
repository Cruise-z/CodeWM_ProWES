"""
Tank entity module for the tank battle game.

This module defines the Tank class which handles tank movement and firing behaviors.
"""

from typing import Tuple


class Tank:
    """Represents a tank entity in the game with movement and firing capabilities."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), direction: float = 0.0) -> None:
        """Initialize the tank with a position and direction.
        
        Args:
            position: The initial position of the tank as (x, y) coordinates.
            direction: The initial direction of the tank in degrees.
        """
        self._position = position
        self._direction = direction
    
    def move(self) -> None:
        """Move the tank forward in its current direction.
        
        This method updates the tank's position based on its current direction.
        """
        # In a real implementation, this would calculate new position based on
        # speed, time delta, and current direction
        pass
    
    def fire(self) -> None:
        """Fire a projectile from the tank.
        
        This method would typically create a new projectile at the tank's position
        and direction.
        """
        # In a real implementation, this would create a new projectile object
        pass