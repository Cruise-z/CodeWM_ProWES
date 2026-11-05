"""
Tank domain entity module for the tank battle game.

This module implements the tank movement and firing logic.
"""

from typing import Tuple


class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""
    
    def __init__(self) -> None:
        """Initialize the tank with default position and state."""
        self._position: Tuple[float, float] = (0.0, 0.0)
        self._direction: float = 0.0  # In degrees
    
    def move(self) -> None:
        """Move the tank forward based on its current direction.
        
        This method updates the tank's position according to its direction
        and a fixed movement speed.
        """
        # In a real implementation, this would update position based on
        # direction and speed, but for now we'll just print a message
        print("Tank moved")
    
    def fire(self) -> None:
        """Fire a projectile from the tank.
        
        This method would typically create a new projectile at the tank's
        position and direction.
        """
        # In a real implementation, this would create a projectile
        # but for now we'll just print a message
        print("Tank fired projectile")