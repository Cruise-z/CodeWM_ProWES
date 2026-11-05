"""
Tank entity module for the tank battle game.

This module defines the Tank class responsible for tank movement and firing logic.
"""

from typing import Tuple


class Tank:
    """
    Represents a tank in the battle game.
    
    This class handles tank movement and firing capabilities.
    """
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0)) -> None:
        """
        Initialize the tank with a given position.
        
        Args:
            position: The initial position of the tank as (x, y) coordinates.
        """
        self._position = position
        self._angle = 0.0
    
    def move(self, distance: float = 1.0) -> None:
        """
        Move the tank forward by a specified distance.
        
        Args:
            distance: The distance to move forward. Defaults to 1.0.
        """
        # In a real implementation, this would update the tank's position
        # based on its current angle and the given distance
        pass
    
    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        This method would typically create a new projectile at the tank's
        current position and heading.
        """
        # In a real implementation, this would create and launch a projectile
        pass