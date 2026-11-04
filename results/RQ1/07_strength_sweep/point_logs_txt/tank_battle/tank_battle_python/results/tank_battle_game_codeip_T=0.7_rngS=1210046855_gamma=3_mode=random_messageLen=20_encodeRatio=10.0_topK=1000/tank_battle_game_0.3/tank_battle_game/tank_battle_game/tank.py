"""
Tank domain entity module for the tank battle game.

This module implements the Tank class which handles tank movement and firing logic.
"""

from typing import Tuple


class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), 
                 direction: float = 0.0) -> None:
        """
        Initialize a tank with a position and direction.
        
        Args:
            position: The initial (x, y) coordinates of the tank
            direction: The direction the tank is facing in degrees
        """
        self._position = position
        self._direction = direction
    
    def move(self) -> None:
        """
        Move the tank forward based on its current direction.
        
        This method would typically update the tank's position based on its
        direction and speed, but for this simple implementation we'll just
        print a message.
        """
        print("Tank moving forward")
    
    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        This method would typically create a new projectile at the tank's
        position and direction, but for this simple implementation we'll
        just print a message.
        """
        print("Tank firing projectile")
    
    @property
    def position(self) -> Tuple[float, float]:
        """
        Get the current position of the tank.
        
        Returns:
            The (x, y) coordinates of the tank
        """
        return self._position
    
    @property
    def direction(self) -> float:
        """
        Get the current direction of the tank.
        
        Returns:
            The direction the tank is facing in degrees
        """
        return self._direction