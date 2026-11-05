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
        # based on speed, direction, and time elapsed
        pass

    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        This method would typically create and launch a projectile object.
        """
        # In a real implementation, this would create and launch a projectile
        pass

    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the tank.
        
        Returns:
            The (x, y) coordinates of the tank.
        """
        return self._position

    def set_position(self, position: Tuple[float, float]) -> None:
        """
        Set the position of the tank.
        
        Args:
            position: The new (x, y) coordinates for the tank.
        """
        self._position = position

    def get_direction(self) -> float:
        """
        Get the current direction of the tank.
        
        Returns:
            The direction of the tank in degrees.
        """
        return self._direction

    def set_direction(self, direction: float) -> None:
        """
        Set the direction of the tank.
        
        Args:
            direction: The new direction for the tank in degrees.
        """
        self._direction = direction