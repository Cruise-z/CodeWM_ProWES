"""
Tank domain entity module for the tank battle game.

This module implements the Tank class which handles tank movement and firing logic.
"""

from typing import Tuple


class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), 
                 direction: float = 0.0) -> None:
        """
        Initialize a tank with optional starting position and direction.
        
        Args:
            position: The initial (x, y) coordinates of the tank
            direction: The initial direction of the tank in degrees
        """
        self._position = position
        self._direction = direction
    
    def move(self) -> None:
        """
        Move the tank forward in its current direction.
        
        This method updates the tank's position based on its current direction
        and a predefined movement speed.
        """
        # In a real implementation, this would calculate new position
        # based on current position, direction, and movement speed
        pass
    
    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        This method would create and launch a projectile from the tank's position
        in its current direction.
        """
        # In a real implementation, this would create a projectile instance
        # and set its initial position and direction based on tank's state
        pass