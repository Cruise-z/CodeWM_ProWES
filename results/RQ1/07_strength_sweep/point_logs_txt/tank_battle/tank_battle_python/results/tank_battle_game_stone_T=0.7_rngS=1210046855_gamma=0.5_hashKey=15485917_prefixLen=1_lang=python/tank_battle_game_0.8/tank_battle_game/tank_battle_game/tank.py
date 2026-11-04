"""
Tank entity module for the tank battle game.

This module defines the Tank class responsible for tank movement and firing behavior.
"""

from typing import Tuple


class Tank:
    """
    Represents a tank in the battle game.
    
    This class encapsulates the behavior of a tank including movement and firing capabilities.
    """

    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), direction: float = 0.0) -> None:
        """
        Initialize the tank with position and direction.
        
        Args:
            position: The initial (x, y) coordinates of the tank.
            direction: The initial direction the tank is facing in degrees.
        """
        self._position = position
        self._direction = direction

    def move(self) -> None:
        """
        Move the tank forward based on its current direction.
        
        This method updates the tank's position according to its current direction
        and a fixed movement speed.
        """
        # In a real implementation, this would calculate new position based on direction and speed
        # For now, we'll just print a message to indicate movement
        print(f"Tank moving at position {self._position} in direction {self._direction} degrees")

    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        This method initiates the firing action which would typically create a new projectile.
        """
        # In a real implementation, this would create and launch a projectile
        # For now, we'll just print a message to indicate firing
        print("Tank fired a projectile")