"""
Tank domain entity module for the tank battle game.

This module implements the tank entity with movement and firing capabilities.
"""

from typing import Tuple


class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""
    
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
        """
        # In a real implementation, this would calculate new position
        # based on speed, time, and direction
        pass
    
    def fire(self) -> None:
        """Fire a projectile from the tank.
        
        This method would typically create a new projectile at the tank's
        position and heading.
        """
        # In a real implementation, this would create a new projectile
        # with appropriate starting position and velocity
        pass
    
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