"""
Tank entity module for the tank battle game.

This module defines the Tank class which handles tank movement and firing logic.
"""

from typing import Tuple


class Tank:
    """
    Represents a tank in the battle game.
    
    This class encapsulates the behavior of a tank including movement and firing capabilities.
    """
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), direction: float = 0.0) -> None:
        """
        Initialize a tank with a given position and direction.
        
        Args:
            position: The initial (x, y) coordinates of the tank.
            direction: The initial facing direction of the tank in degrees.
        """
        self._position = position
        self._direction = direction
    
    def move(self) -> None:
        """
        Move the tank forward in its current direction.
        
        This method updates the tank's position based on its current direction.
        """
        # In a real implementation, this would calculate new position based on speed and direction
        # For now, we'll just print a message to indicate movement
        print(f"Tank moved to position {self._position} at direction {self._direction} degrees")
    
    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        This method would typically create a new projectile at the tank's position
        and direction, but for now it just prints a message.
        """
        print(f"Tank fired projectile from position {self._position} at direction {self._direction} degrees")