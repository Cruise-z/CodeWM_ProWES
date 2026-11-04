"""
Tank entity module for the tank battle game.

This module defines the Tank class which handles tank movement and firing logic.
"""

from typing import Tuple


class Tank:
    """Represents a tank in the battle game."""

    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), 
                 direction: float = 0.0) -> None:
        """
        Initialize a tank with position and direction.
        
        Args:
            position: Initial position of the tank as (x, y) tuple
            direction: Initial direction of the tank in degrees
        """
        self._position = position
        self._direction = direction

    def move(self) -> None:
        """
        Move the tank forward.
        
        Updates the tank's position based on its current direction.
        """
        # In a real implementation, this would update position based on direction
        # For now, we'll just print a message to indicate movement
        print(f"Tank moved to position {self._position} at direction {self._direction} degrees")

    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        This method would typically create a new projectile object.
        """
        # In a real implementation, this would create and launch a projectile
        # For now, we'll just print a message to indicate firing
        print("Tank fired a projectile")
        
    @property
    def position(self) -> Tuple[float, float]:
        """
        Get the current position of the tank.
        
        Returns:
            The tank's position as (x, y) tuple
        """
        return self._position
        
    @property
    def direction(self) -> float:
        """
        Get the current direction of the tank.
        
        Returns:
            The tank's direction in degrees
        """
        return self._direction