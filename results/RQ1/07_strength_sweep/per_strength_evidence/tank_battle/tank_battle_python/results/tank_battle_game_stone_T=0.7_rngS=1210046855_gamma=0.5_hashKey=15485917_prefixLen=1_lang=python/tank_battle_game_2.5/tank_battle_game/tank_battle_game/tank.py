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
        # In a more complex implementation, this would contain actual movement logic
        # For now, we just print a message to indicate movement
        print("Tank moved")
    
    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        This method initiates the firing action of the tank.
        """
        # In a more complex implementation, this would create a projectile
        # For now, we just print a message to indicate firing
        print("Tank fired projectile")