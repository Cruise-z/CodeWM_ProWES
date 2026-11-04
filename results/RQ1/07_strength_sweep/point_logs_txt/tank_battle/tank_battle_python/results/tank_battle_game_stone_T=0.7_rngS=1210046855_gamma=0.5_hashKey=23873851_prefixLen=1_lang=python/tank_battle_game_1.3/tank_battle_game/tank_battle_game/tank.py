"""
Tank entity module for the tank battle game.

This module defines the Tank class which handles tank movement and firing logic.
"""

from typing import Tuple


class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""

    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), direction: float = 0.0) -> None:
        """
        Initialize the tank with a position and direction.
        
        Args:
            position: Initial position of the tank as (x, y) tuple
            direction: Initial direction of the tank in degrees
        """
        self._position = position
        self._direction = direction

    def move(self) -> None:
        """
        Move the tank forward in its current direction.
        
        This method would typically update the tank's position based on its 
        direction and speed, but for this simplified implementation we'll just
        print a message to indicate movement.
        """
        print("Tank moved forward")

    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        This method would typically create a new projectile at the tank's 
        position and direction, but for this simplified implementation we'll 
        just print a message to indicate firing.
        """
        print("Tank fired projectile")