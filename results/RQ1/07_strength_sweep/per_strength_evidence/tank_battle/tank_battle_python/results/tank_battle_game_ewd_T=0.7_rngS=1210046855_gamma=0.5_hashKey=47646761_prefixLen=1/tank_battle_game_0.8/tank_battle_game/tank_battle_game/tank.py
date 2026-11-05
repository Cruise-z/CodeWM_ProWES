"""
Tank entity module for the tank battle game.

This module defines the Tank class which handles tank movement and firing logic.
"""

from typing import Tuple


class Tank:
    """
    Tank entity class representing a tank in the battle game.
    
    This class encapsulates the behavior of a tank including movement and firing capabilities.
    """

    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), direction: float = 0.0) -> None:
        """
        Initialize the tank with a position and direction.
        
        Args:
            position: The initial (x, y) coordinates of the tank.
            direction: The initial direction of the tank in degrees.
        """
        self._position = position
        self._direction = direction

    def move(self) -> None:
        """
        Move the tank forward in its current direction.
        
        This method updates the tank's position based on its current direction.
        """
        # In a real implementation, this would calculate new position
        # based on direction and speed, but we'll keep it simple for now
        pass

    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        This method would typically create and launch a projectile object.
        """
        # In a real implementation, this would create and launch a projectile
        # but we'll keep it simple for now
        pass