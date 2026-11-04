"""
Tank domain entity module for the tank battle game.

This module implements the Tank class which handles tank movement and firing behaviors.
"""

from typing import Tuple, Optional


class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""

    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), direction: float = 0.0) -> None:
        """
        Initialize the tank with a position and direction.

        Args:
            position: The initial (x, y) coordinates of the tank.
            direction: The initial facing direction of the tank in degrees.
        """
        self._position = position
        self._direction = direction

    def move(self) -> None:
        """
        Move the tank forward in its current direction.
        
        This method updates the tank's position based on its current direction
        and a predefined speed. The implementation assumes a simple movement
        where the tank moves in a straight line at a constant speed.
        """
        # In a real implementation, this would calculate new position based on
        # direction and speed, but for this minimal example we'll just print
        # a message indicating movement
        print(f"Tank moved to position {self._position} at direction {self._direction}")

    def fire(self) -> Optional[Tuple[float, float]]:
        """
        Fire a projectile from the tank.
        
        Returns:
            The initial position of the fired projectile, or None if no projectile was fired.
        """
        # In a real implementation, this would create a new projectile object
        # and return its initial position. For this minimal example, we'll
        # simulate firing by returning the current tank position
        print(f"Tank fired projectile from position {self._position}")
        return self._position