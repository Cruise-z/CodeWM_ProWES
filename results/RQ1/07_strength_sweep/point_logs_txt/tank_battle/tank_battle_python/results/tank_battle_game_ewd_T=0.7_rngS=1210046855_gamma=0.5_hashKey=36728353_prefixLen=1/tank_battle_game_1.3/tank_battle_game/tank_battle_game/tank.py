"""
Tank domain entity module for the tank battle game.

This module implements the tank entity with movement and firing capabilities.
"""

from typing import Tuple


class Tank:
    """Represents a tank in the battle game."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), 
                 direction: float = 0.0) -> None:
        """
        Initialize the tank with a position and direction.
        
        Args:
            position: The initial position of the tank as (x, y) coordinates.
            direction: The initial direction of the tank in degrees.
        """
        self._position = position
        self._direction = direction
    
    def move(self) -> None:
        """
        Move the tank forward in its current direction.
        
        This method updates the tank's position based on its current direction
        and a fixed movement speed.
        """
        # In a real implementation, this would update position based on direction
        # and movement speed, but for now we'll just print a message
        print("Tank moved forward")
    
    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        This method would typically create a new projectile at the tank's
        current position and direction.
        """
        # In a real implementation, this would create a projectile object
        # but for now we'll just print a message
        print("Tank fired a projectile")