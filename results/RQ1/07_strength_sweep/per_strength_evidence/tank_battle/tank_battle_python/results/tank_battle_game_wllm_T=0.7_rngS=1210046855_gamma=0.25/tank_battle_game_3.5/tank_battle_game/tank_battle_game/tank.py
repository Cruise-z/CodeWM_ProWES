"""
Tank entity module for the tank battle game.

This module defines the Tank class which handles tank movement and firing logic.
"""

from typing import Tuple


class Tank:
    """Represents a tank entity in the game with movement and firing capabilities."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), direction: float = 0.0) -> None:
        """Initialize the tank with a position and direction.
        
        Args:
            position: The initial position of the tank as (x, y) coordinates.
            direction: The initial direction the tank is facing in degrees.
        """
        self._position = position
        self._direction = direction
    
    def move(self) -> None:
        """Move the tank forward in its current direction.
        
        This method updates the tank's position based on its current direction.
        In a more complex implementation, this might involve physics calculations.
        """
        # For simplicity, we're just printing a message here
        # In a real implementation, this would update the tank's position
        print("Tank moved forward")
    
    def fire(self) -> None:
        """Fire a projectile from the tank.
        
        This method would typically create a new projectile at the tank's position
        and direction, but for now we just print a message.
        """
        # For simplicity, we're just printing a message here
        # In a real implementation, this would create a new projectile
        print("Tank fired a projectile")
    
    @property
    def position(self) -> Tuple[float, float]:
        """Get the current position of the tank.
        
        Returns:
            The tank's position as (x, y) coordinates.
        """
        return self._position
    
    @property
    def direction(self) -> float:
        """Get the current direction the tank is facing.
        
        Returns:
            The tank's direction in degrees.
        """
        return self._direction
    
    @direction.setter
    def direction(self, value: float) -> None:
        """Set the direction the tank is facing.
        
        Args:
            value: The new direction in degrees.
        """
        self._direction = value