"""
Tank entity module for the tank battle game.

This module defines the Tank class which handles tank movement and firing logic.
"""

from typing import Tuple


class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0)) -> None:
        """
        Initialize the tank with a given position.
        
        Args:
            position: The initial position of the tank as (x, y) coordinates.
        """
        self._position = position
    
    def move(self) -> None:
        """
        Move the tank in the game world.
        
        This method would contain the logic for moving the tank,
        such as updating its position based on input or AI decisions.
        """
        # In a more complete implementation, this would update the tank's position
        # For now, we'll just print a message indicating movement
        print(f"Tank moved to position {self._position}")
    
    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        This method would initiate the firing process, creating a projectile
        at the tank's current position.
        """
        # In a more complete implementation, this would create a new projectile
        # For now, we'll just print a message indicating firing
        print(f"Tank fired from position {self._position}")