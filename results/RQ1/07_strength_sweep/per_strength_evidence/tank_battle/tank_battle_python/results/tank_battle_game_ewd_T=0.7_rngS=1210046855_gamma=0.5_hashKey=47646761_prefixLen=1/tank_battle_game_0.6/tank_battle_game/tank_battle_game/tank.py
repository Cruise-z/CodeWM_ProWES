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
        self._health = 100

    def move(self) -> None:
        """
        Move the tank in the game world.
        
        This method would contain the logic for moving the tank,
        such as updating its position based on input or physics.
        """
        # In a more complex implementation, this might update position
        # based on velocity, input controls, etc.
        pass

    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        This method would initiate the firing of a projectile from the tank's
        current position and orientation.
        """
        # In a more complex implementation, this might create a new projectile
        # at the tank's position with appropriate initial velocity
        pass

    @property
    def position(self) -> Tuple[float, float]:
        """
        Get the current position of the tank.
        
        Returns:
            The tank's position as (x, y) coordinates.
        """
        return self._position

    @property
    def health(self) -> int:
        """
        Get the current health of the tank.
        
        Returns:
            The tank's health points.
        """
        return self._health