"""
Projectile entity module for the tank battle game.

This module implements the projectile movement and interaction logic.
"""

from typing import Tuple


class Projectile:
    """
    Represents a projectile in the battle game.
    
    This class handles projectile movement and interaction with game elements.
    """

    def __init__(self, position: Tuple[float, float] = (0.0, 0.0)) -> None:
        """
        Initialize the projectile with a position.
        
        Args:
            position: The initial position of the projectile as (x, y) tuple.
        """
        self.position = position
    
    def move(self) -> None:
        """
        Move the projectile in the game world.
        
        This method updates the projectile's position based on movement logic.
        """
        # In a more complex implementation, this would contain actual movement logic
        # For now, we just print a message to indicate movement
        print("Projectile moved")
    
    def interact(self) -> None:
        """
        Interact with environment or objects in the game world.
        
        This method handles interactions such as hitting targets or terrain.
        """
        # In a more complex implementation, this would contain interaction logic
        # For now, we just print a message to indicate interaction
        print("Projectile interacted with environment")