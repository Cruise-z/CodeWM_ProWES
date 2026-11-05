"""
Tank domain entity module for the tank battle game.

This module implements the tank entity with movement and firing capabilities.
"""

from typing import Tuple


class Tank:
    """Represents a tank in the battle game."""

    def __init__(self, position: Tuple[float, float] = (0.0, 0.0)) -> None:
        """
        Initialize the tank with a position.
        
        Args:
            position: Initial position of the tank as (x, y) tuple.
        """
        self._position = position
        self._direction = 0.0  # Angle in degrees

    def move(self) -> None:
        """
        Move the tank forward.
        
        This method updates the tank's position based on its current direction.
        """
        # In a real implementation, this would update the position based on
        # direction and speed, but for now we'll just print a message
        print("Tank moved forward")

    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        This method would typically create a new projectile at the tank's
        position and direction.
        """
        # In a real implementation, this would create a projectile
        # For now, we'll just print a message
        print("Tank fired a projectile")