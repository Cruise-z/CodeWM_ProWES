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
            position: Initial (x, y) coordinates of the tank
            direction: Initial direction of the tank in degrees
        """
        self._position = position
        self._direction = direction
    
    def move(self) -> None:
        """
        Move the tank forward.
        
        Updates the tank's position based on its current direction.
        """
        # In a real implementation, this would update the position
        # based on direction and speed
        pass
    
    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        This method would typically create a new projectile at the tank's
        position and direction.
        """
        # In a real implementation, this would create a projectile
        pass