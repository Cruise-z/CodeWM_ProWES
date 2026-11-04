"""
Tank domain entity module for the tank battle game.

This module implements the tank movement and firing behaviors
as specified in the game design.
"""

from typing import Tuple


class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), 
                 direction: float = 0.0) -> None:
        """
        Initialize the tank with a position and direction.
        
        Args:
            position: Initial position of the tank as (x, y) tuple
            direction: Initial direction of the tank in degrees
        """
        self.position = position
        self.direction = direction
    
    def move(self) -> None:
        """
        Move the tank forward in its current direction.
        
        This method updates the tank's position based on its direction
        and a predefined movement speed.
        """
        # In a real implementation, this would update position based on direction and speed
        # For now, we'll just print a message indicating the action
        print("Tank moved forward")
    
    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        This method initiates the firing process which would create
        a projectile object in the game world.
        """
        # In a real implementation, this would create and launch a projectile
        # For now, we'll just print a message indicating the action
        print("Tank fired projectile")