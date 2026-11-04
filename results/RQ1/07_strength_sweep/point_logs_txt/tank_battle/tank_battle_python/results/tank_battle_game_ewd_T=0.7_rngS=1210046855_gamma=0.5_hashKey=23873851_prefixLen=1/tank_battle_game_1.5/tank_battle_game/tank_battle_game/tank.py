"""
Tank entity module for the tank battle game.

This module defines the Tank class which handles tank movement and firing logic.
"""

from typing import Optional


class Tank:
    """Represents a tank in the battle game."""

    def __init__(self, x: float = 0.0, y: float = 0.0) -> None:
        """
        Initialize a tank with optional starting position.
        
        Args:
            x: Initial x-coordinate of the tank (default: 0.0)
            y: Initial y-coordinate of the tank (default: 0.0)
        """
        self._x = x
        self._y = y

    def move(self, dx: float = 0.0, dy: float = 0.0) -> None:
        """
        Move the tank by specified deltas.
        
        Args:
            dx: Change in x-coordinate
            dy: Change in y-coordinate
        """
        self._x += dx
        self._y += dy

    def fire(self) -> Optional[str]:
        """
        Fire a projectile from the tank.
        
        Returns:
            str: A message indicating the projectile was fired,
                 or None if no projectile could be fired.
        """
        # In a more complex implementation, this might return a Projectile object
        # For now, we'll just return a simple message
        return "Projectile fired"