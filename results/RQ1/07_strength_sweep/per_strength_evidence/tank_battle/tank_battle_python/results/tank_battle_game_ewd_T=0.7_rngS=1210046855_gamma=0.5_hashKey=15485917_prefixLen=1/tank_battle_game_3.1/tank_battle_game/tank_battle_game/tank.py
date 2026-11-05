"""
Tank entity module for the tank battle game.

This module defines the Tank class responsible for tank movement and firing logic.
"""

from typing import Optional


class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""

    def __init__(self) -> None:
        """
        Initialize the tank with default position and state.
        
        Sets up initial tank properties including position and firing status.
        """
        self._x_position: float = 0.0
        self._y_position: float = 0.0
        self._is_firing: bool = False

    def move(self) -> None:
        """
        Move the tank within the game environment.
        
        This method updates the tank's position based on its current movement logic.
        For this simplified implementation, we just print a movement action.
        """
        # In a more complex implementation, this would calculate new position
        # based on velocity, direction, and game physics
        self._x_position += 1.0
        self._y_position += 1.0
        print("Tank moved")

    def fire(self) -> Optional[bool]:
        """
        Fire a projectile from the tank.
        
        Returns:
            Optional[bool]: True if projectile was fired, None otherwise.
        """
        # Simplified firing logic - in a real game this would create a projectile
        self._is_firing = True
        print("Tank fired projectile")
        return True