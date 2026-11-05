"""
Tank entity module for the tank battle game.

This module defines the Tank class which handles tank movement and firing behavior.
"""

from typing import Tuple


class Tank:
    """Represents a tank entity in the game."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0)) -> None:
        """Initialize the tank with a starting position.
        
        Args:
            position: The initial position of the tank as (x, y) coordinates.
        """
        self._position = position
    
    def move(self) -> None:
        """Move the tank.
        
        This method would contain the logic for moving the tank,
        such as updating its position based on input or AI behavior.
        """
        # In a more complete implementation, this would update the tank's position
        # For now, we just print a message to indicate movement
        print("Tank moved")
    
    def fire(self) -> None:
        """Fire a projectile from the tank.
        
        This method would contain the logic for firing a projectile,
        such as creating a new projectile object at the tank's position.
        """
        # In a more complete implementation, this would create a new projectile
        # For now, we just print a message to indicate firing
        print("Tank fired projectile")