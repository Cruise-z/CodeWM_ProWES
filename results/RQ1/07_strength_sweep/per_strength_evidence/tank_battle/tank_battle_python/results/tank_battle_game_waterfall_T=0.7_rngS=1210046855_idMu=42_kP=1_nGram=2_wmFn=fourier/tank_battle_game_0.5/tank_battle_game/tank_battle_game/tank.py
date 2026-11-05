"""
Tank domain entity module for the tank battle game.

This module implements the tank entity with movement and firing capabilities.
"""

from typing import Tuple


class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""

    def __init__(self, position: Tuple[float, float] = (0.0, 0.0)) -> None:
        """
        Initialize the tank with a given position.
        
        Args:
            position: Initial position of the tank as (x, y) coordinates.
        """
        self._position = position
        self._health = 100

    def move(self) -> None:
        """
        Move the tank in the game world.
        
        This method would typically update the tank's position based on
        user input or AI behavior.
        """
        # In a more complex implementation, this might update position
        # based on input or AI decisions
        pass

    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        This method would typically create a new projectile at the tank's
        current position and direction.
        """
        # In a more complex implementation, this might create a projectile
        # instance and add it to the game world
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