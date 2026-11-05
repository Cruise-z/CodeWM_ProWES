"""
Tank entity module for the tank battle game.

This module defines the Tank class which handles tank movement and firing logic.
"""

from typing import Optional


class Tank:
    """Represents a tank in the battle game."""

    def __init__(self, position: tuple = (0, 0), direction: float = 0.0) -> None:
        """
        Initialize the tank with a position and direction.
        
        Args:
            position: Tuple representing the tank's x and y coordinates.
            direction: Float representing the tank's facing direction in degrees.
        """
        self._position = position
        self._direction = direction

    def move(self, distance: float = 1.0) -> None:
        """
        Move the tank forward in its current direction.
        
        Args:
            distance: Distance to move forward (default: 1.0).
        """
        # In a real implementation, this would update the tank's position
        # based on its direction and the given distance
        pass

    def fire(self) -> Optional[tuple]:
        """
        Fire a projectile from the tank.
        
        Returns:
            Optional tuple representing the projectile's initial position,
            or None if no projectile was fired.
        """
        # In a real implementation, this would create and return
        # a projectile object at the tank's current position and direction
        return self._position