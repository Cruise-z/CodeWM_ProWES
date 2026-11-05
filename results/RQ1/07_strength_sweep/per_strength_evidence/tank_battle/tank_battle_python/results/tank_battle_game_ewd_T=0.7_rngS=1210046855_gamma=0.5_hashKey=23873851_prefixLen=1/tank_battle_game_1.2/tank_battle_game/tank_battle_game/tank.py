"""
Tank entity module for the tank battle game.

This module defines the Tank class which handles tank movement and firing logic.
"""

from typing import Tuple


class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""

    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), direction: float = 0.0) -> None:
        """
        Initialize a tank with a given position and direction.
        
        Args:
            position: Initial position of the tank as (x, y) tuple
            direction: Initial direction of the tank in degrees
        """
        self._position = position
        self._direction = direction

    def move(self) -> None:
        """
        Move the tank forward based on its current direction.
        
        This method updates the tank's position according to its current 
        direction and speed.
        """
        # In a real implementation, this would calculate new position
        # based on direction and speed, but for now we'll just print a message
        print("Tank moved")

    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        This method would typically create a new projectile at the tank's
        position and direction.
        """
        # In a real implementation, this would create a projectile
        # but for now we'll just print a message
        print("Tank fired projectile")