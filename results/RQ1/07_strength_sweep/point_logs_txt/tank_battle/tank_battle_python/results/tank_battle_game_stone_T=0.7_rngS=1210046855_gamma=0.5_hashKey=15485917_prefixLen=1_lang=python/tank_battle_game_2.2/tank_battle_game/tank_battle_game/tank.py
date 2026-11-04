"""
Tank entity module for the tank battle game.

This module implements the tank movement and firing logic.
"""

from typing import Tuple


class Tank:
    """
    Tank entity class representing a player-controlled tank.
    
    This class handles tank movement and firing behaviors.
    """

    def __init__(self, position: Tuple[float, float] = (0.0, 0.0)) -> None:
        """
        Initialize the tank with a given position.
        
        Args:
            position: Initial position of the tank as (x, y) tuple.
        """
        self._position = position
        self._health = 100

    def move(self) -> None:
        """
        Move the tank.
        
        This method implements the tank's movement logic.
        """
        # In a more complex implementation, this would update the tank's position
        # based on input controls or AI decisions
        print("Tank moved")

    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        This method implements the tank's firing behavior.
        """
        # In a more complex implementation, this would create a new projectile
        # at the tank's current position
        print("Tank fired projectile")
        
    @property
    def position(self) -> Tuple[float, float]:
        """
        Get the current position of the tank.
        
        Returns:
            The tank's position as (x, y) tuple.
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