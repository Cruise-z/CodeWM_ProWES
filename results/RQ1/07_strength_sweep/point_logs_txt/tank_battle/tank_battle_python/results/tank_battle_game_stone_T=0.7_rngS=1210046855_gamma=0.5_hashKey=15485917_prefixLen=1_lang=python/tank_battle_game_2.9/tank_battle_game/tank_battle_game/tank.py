"""
Tank entity module for the tank battle game.

This module implements the tank movement and firing logic.
"""

from typing import Tuple


class Tank:
    """
    Represents a tank in the battle game.
    
    This class handles tank movement and firing capabilities.
    """

    def __init__(self, position: Tuple[float, float] = (0.0, 0.0)) -> None:
        """
        Initialize the tank with a position.
        
        Args:
            position: The initial position of the tank as (x, y) tuple.
        """
        self.position = position
    
    def move(self) -> None:
        """
        Move the tank in the game world.
        
        This method updates the tank's position based on movement logic.
        """
        # Placeholder for actual movement logic
        print("Tank moved")
    
    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        This method initiates the firing action.
        """
        # Placeholder for actual firing logic
        print("Tank fired projectile")