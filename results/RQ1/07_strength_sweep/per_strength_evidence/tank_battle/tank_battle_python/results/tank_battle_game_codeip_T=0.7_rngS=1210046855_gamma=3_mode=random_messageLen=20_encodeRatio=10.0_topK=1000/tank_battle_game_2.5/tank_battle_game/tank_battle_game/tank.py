"""
Tank entity module for the tank battle game.

This module defines the Tank class which handles tank movement and firing logic.
"""

from typing import Tuple


class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0)) -> None:
        """
        Initialize the tank with a default position.
        
        Args:
            position: The initial (x, y) position of the tank.
        """
        self._position = position
    
    def move(self) -> None:
        """
        Move the tank in the game world.
        
        This method would typically update the tank's position based on
        user input or AI behavior.
        """
        # In a real implementation, this would update self._position
        # based on movement logic
        pass
    
    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        This method would typically create a new projectile at the tank's
        current position and set its initial trajectory.
        """
        # In a real implementation, this would create a projectile
        # at the tank's current position
        pass