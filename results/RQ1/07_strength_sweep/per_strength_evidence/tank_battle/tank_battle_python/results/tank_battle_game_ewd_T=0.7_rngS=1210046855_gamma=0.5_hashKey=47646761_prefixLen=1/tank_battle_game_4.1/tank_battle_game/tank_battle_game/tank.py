"""
Tank domain entity module for the tank battle game.

This module implements the Tank class which handles tank movement and firing behaviors.
"""

from typing import Tuple, Optional


class Tank:
    """
    Tank domain entity class.
    
    This class represents a tank in the battle game, handling its movement
    and firing capabilities.
    """
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), 
                 direction: float = 0.0) -> None:
        """
        Initialize a tank with optional initial position and direction.
        
        Args:
            position: Initial (x, y) coordinates of the tank
            direction: Initial facing direction in degrees
        """
        self._position = position
        self._direction = direction
    
    def move(self) -> None:
        """
        Move the tank forward based on its current direction.
        
        This method updates the tank's position according to its current
        direction and speed.
        """
        # Implementation of tank movement logic
        # For now, we'll just print a message indicating the action
        print("Tank moving forward")
        
    def fire(self) -> Optional[Tuple[float, float]]:
        """
        Fire a projectile from the tank.
        
        Returns:
            The starting position of the fired projectile, or None if
            firing is not possible.
        """
        # Implementation of tank firing logic
        # For now, we'll just print a message indicating the action
        print("Tank firing projectile")
        return self._position