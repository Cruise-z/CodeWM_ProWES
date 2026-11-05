"""
Tank domain entity module for the tank battle game.

This module implements the tank entity with movement and firing capabilities.
"""

from typing import Tuple


class Tank:
    """
    Tank entity class representing a player-controlled vehicle in the game.
    
    This class encapsulates the behavior of a tank including movement and
    projectile firing capabilities.
    """

    def __init__(self, position: Tuple[float, float] = (0.0, 0.0)) -> None:
        """
        Initialize the tank with a given position.
        
        Args:
            position: Initial position of the tank as (x, y) coordinates.
                      Defaults to (0.0, 0.0).
        """
        self._position = position
        self._direction = 0.0  # Angle in degrees

    def move(self) -> None:
        """
        Move the tank forward in its current direction.
        
        Updates the tank's position based on its direction and speed.
        """
        # In a real implementation, this would calculate new position
        # based on speed, direction, and time elapsed
        pass

    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        This method would typically create a new projectile at the tank's
        position and direction.
        """
        # In a real implementation, this would create and launch a projectile
        pass