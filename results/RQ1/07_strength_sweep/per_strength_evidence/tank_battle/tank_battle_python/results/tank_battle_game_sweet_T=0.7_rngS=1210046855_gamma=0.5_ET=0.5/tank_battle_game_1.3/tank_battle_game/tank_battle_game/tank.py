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
        self._direction = 0.0  # Facing direction in degrees

    def move(self) -> None:
        """
        Move the tank forward based on its current direction.
        
        This method updates the tank's position according to its direction
        and speed. For simplicity, we assume a fixed speed of 1 unit per move.
        """
        # In a real implementation, this would calculate new position
        # based on current position, direction, and speed
        pass

    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        This method would typically create a new projectile at the tank's
        position and direction.
        """
        # In a real implementation, this would create a projectile
        # at the tank's current position and heading
        pass

    @property
    def position(self) -> Tuple[float, float]:
        """
        Get the current position of the tank.
        
        Returns:
            The tank's position as (x, y) tuple.
        """
        return self._position

    @property
    def direction(self) -> float:
        """
        Get the current direction the tank is facing.
        
        Returns:
            The tank's direction in degrees.
        """
        return self._direction

    @direction.setter
    def direction(self, value: float) -> None:
        """
        Set the direction the tank is facing.
        
        Args:
            value: New direction in degrees.
        """
        self._direction = value