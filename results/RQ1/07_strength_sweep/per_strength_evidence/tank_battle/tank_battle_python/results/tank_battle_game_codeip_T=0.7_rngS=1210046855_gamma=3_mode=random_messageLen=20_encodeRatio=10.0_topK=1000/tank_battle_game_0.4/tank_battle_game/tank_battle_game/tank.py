"""
Tank domain entity module for the tank battle game.

This module implements the Tank class which handles tank movement and firing logic.
"""

from typing import Optional


class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""

    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0) -> None:
        """
        Initialize a tank with position and direction.
        
        Args:
            x: X coordinate of the tank's position
            y: Y coordinate of the tank's position
            direction: Direction the tank is facing in degrees
        """
        self._x = x
        self._y = y
        self._direction = direction

    def move(self, distance: float = 1.0) -> None:
        """
        Move the tank forward in its current direction.
        
        Args:
            distance: Distance to move forward (default: 1.0)
        """
        # In a real implementation, this would update the tank's position
        # based on its direction and the given distance
        pass

    def fire(self) -> Optional[bool]:
        """
        Fire a projectile from the tank.
        
        Returns:
            True if firing was successful, None otherwise
        """
        # In a real implementation, this would create and launch a projectile
        return True