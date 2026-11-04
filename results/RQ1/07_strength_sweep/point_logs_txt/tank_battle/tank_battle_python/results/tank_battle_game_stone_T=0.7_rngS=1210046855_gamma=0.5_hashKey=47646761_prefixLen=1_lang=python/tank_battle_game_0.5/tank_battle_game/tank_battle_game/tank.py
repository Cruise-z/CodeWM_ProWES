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
            position: Initial position of the tank as (x, y) tuple.
                      Defaults to (0.0, 0.0).
        """
        self._position = position
        self._direction = 0.0  # Angle in degrees

    def move(self) -> None:
        """
        Move the tank forward in its current direction.
        
        This method updates the tank's position based on its current direction
        and a fixed movement speed.
        """
        # In a real implementation, this would update position based on direction
        # and movement speed, but for now we'll just print a message
        print("Tank moved forward")

    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        This method initiates the firing action which would typically create
        a new projectile at the tank's position and direction.
        """
        # In a real implementation, this would create a new projectile
        # but for now we'll just print a message
        print("Tank fired projectile")