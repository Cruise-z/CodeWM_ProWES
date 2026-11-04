"""
Tank domain entity module for the tank battle game.

This module implements the tank entity with movement and firing capabilities.
"""

from typing import Tuple


class Tank:
    """Represents a tank in the battle game."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), 
                 direction: float = 0.0) -> None:
        """Initialize the tank with a position and direction.
        
        Args:
            position: The initial (x, y) position of the tank.
            direction: The initial direction of the tank in degrees.
        """
        self._position = position
        self._direction = direction
    
    def move(self) -> None:
        """Move the tank forward in its current direction.
        
        This method updates the tank's position based on its direction and
        a predefined movement speed.
        """
        # In a real implementation, this would update position based on direction
        # and movement physics
        pass
    
    def fire(self) -> None:
        """Fire a projectile from the tank.
        
        This method creates and launches a projectile in the tank's current
        direction.
        """
        # In a real implementation, this would create a projectile object
        # at the tank's position and direction
        pass