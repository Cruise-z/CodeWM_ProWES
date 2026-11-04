"""
Tank entity module for the tank battle game.

This module defines the Tank class which handles tank movement and firing logic.
"""

from typing import Tuple


class Tank:
    """
    Represents a tank in the battle game.
    
    This class encapsulates the behavior of a tank including movement and firing.
    """

    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), 
                 direction: float = 0.0) -> None:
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
        
        Updates the tank's position based on its current direction and speed.
        """
        # In a real implementation, this would calculate new position
        # based on speed and direction, but for now we'll just print a message
        print("Tank moved forward")

    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        This method would typically create a new projectile at the tank's
        position and direction.
        """
        print("Tank fired a projectile")