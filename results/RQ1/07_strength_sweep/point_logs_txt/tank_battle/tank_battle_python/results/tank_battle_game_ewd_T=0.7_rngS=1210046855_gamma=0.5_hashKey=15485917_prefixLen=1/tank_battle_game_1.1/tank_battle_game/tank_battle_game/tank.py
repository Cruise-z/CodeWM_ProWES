"""
Tank entity module for the tank battle game.

This module implements the tank movement and firing functionality
as specified in the domain entity requirements.
"""

from typing import Tuple


class Tank:
    """
    Represents a tank in the battle game.

    This class handles tank movement and firing operations.
    """

    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), 
                 direction: float = 0.0) -> None:
        """
        Initialize the tank with position and direction.

        Args:
            position: The initial position of the tank as (x, y) coordinates.
            direction: The initial direction the tank is facing in degrees.
        """
        self._position = position
        self._direction = direction

    def move(self, distance: float = 1.0) -> None:
        """
        Move the tank forward or backward.

        Args:
            distance: The distance to move. Positive values move forward,
                     negative values move backward.
        """
        # In a real implementation, this would update the tank's position
        # based on its current direction and the given distance
        pass

    def fire(self) -> None:
        """
        Fire a projectile from the tank.

        This method would typically create and launch a projectile
        from the tank's current position and direction.
        """
        # In a real implementation, this would create a new projectile
        # at the tank's position and direction
        pass