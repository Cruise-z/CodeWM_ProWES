"""
Tank domain entity module for the tank battle game.

This module implements the Tank class which handles tank movement and firing logic.
"""

from typing import Tuple


class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), direction: float = 0.0) -> None:
        """
        Initialize the tank with a position and direction.
        
        Args:
            position: The initial (x, y) coordinates of the tank.
            direction: The initial direction of the tank in degrees.
        """
        self._position = position
        self._direction = direction
    
    def move(self) -> None:
        """
        Move the tank forward based on its current direction.
        
        This method updates the tank's position according to its direction.
        """
        # In a real implementation, this would calculate new position based on direction and speed
        # For now, we'll just print a message to indicate movement
        print("Tank moved")
    
    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        This method would typically create a new projectile at the tank's position
        and set its initial direction to match the tank's direction.
        """
        # In a real implementation, this would create and launch a projectile
        # For now, we'll just print a message to indicate firing
        print("Tank fired projectile")
    
    @property
    def position(self) -> Tuple[float, float]:
        """
        Get the current position of the tank.
        
        Returns:
            The (x, y) coordinates of the tank.
        """
        return self._position
    
    @property
    def direction(self) -> float:
        """
        Get the current direction of the tank.
        
        Returns:
            The direction of the tank in degrees.
        """
        return self._direction