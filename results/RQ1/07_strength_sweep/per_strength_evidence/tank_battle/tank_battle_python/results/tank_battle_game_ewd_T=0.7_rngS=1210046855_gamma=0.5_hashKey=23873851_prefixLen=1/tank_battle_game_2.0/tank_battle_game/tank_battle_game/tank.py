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

    def move(self) -> None:
        """
        Move the tank forward based on its current direction.
        
        This method updates the tank's position according to its current
        direction and speed. For this implementation, we'll assume a fixed
        movement distance.
        """
        # In a real implementation, this would calculate new position
        # based on direction and speed, but for now we'll just print a message
        print("Tank moved forward")

    def fire(self) -> Optional[bool]:
        """
        Fire a projectile from the tank.
        
        Returns:
            bool: True if projectile was fired successfully, None otherwise.
        """
        # In a real implementation, this would create a new projectile
        # at the tank's position and direction
        print("Tank fired projectile")
        return True