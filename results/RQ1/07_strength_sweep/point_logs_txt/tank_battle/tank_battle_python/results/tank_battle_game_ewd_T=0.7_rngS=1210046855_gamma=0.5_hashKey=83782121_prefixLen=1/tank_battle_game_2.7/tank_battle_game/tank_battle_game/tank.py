"""
Tank domain entity module for the tank battle game.

This module implements the Tank class which handles tank movement and firing logic.
"""

from typing import Tuple


class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), 
                 direction: float = 0.0) -> None:
        """Initialize the tank with a position and direction.
        
        Args:
            position: The initial (x, y) position of the tank.
            direction: The initial direction of the tank in degrees.
        """
        self._position = position
        self._direction = direction
        
    def move(self, distance: float = 1.0) -> None:
        """Move the tank forward or backward.
        
        Args:
            distance: The distance to move. Positive moves forward, negative moves backward.
        """
        # In a real implementation, this would update the tank's position
        # based on its current direction and the given distance
        print(f"Tank moved {distance} units")
        
    def fire(self) -> None:
        """Fire a projectile from the tank."""
        # In a real implementation, this would create a new projectile
        # at the tank's current position and direction
        print("Tank fired a projectile")
        
    @property
    def position(self) -> Tuple[float, float]:
        """Get the current position of the tank.
        
        Returns:
            The (x, y) position of the tank.
        """
        return self._position
        
    @property
    def direction(self) -> float:
        """Get the current direction of the tank.
        
        Returns:
            The direction of the tank in degrees.
        """
        return self._direction
        
    @direction.setter
    def direction(self, value: float) -> None:
        """Set the direction of the tank.
        
        Args:
            value: The new direction in degrees.
        """
        self._direction = value