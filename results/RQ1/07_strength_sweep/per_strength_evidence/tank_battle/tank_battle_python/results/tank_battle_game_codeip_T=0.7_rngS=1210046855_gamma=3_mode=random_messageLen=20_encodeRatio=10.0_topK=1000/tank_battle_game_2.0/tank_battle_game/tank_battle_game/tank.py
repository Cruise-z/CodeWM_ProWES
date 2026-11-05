"""
Tank entity module for the tank battle game.

This module defines the Tank class which handles tank movement and firing logic.
"""

from typing import Tuple


class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), direction: float = 0.0) -> None:
        """
        Initialize the tank with a position and direction.
        
        Args:
            position: The initial (x, y) position of the tank.
            direction: The initial direction the tank is facing in degrees.
        """
        self._position = position
        self._direction = direction
    
    def move(self) -> None:
        """
        Move the tank forward based on its current direction.
        
        This method updates the tank's position according to its current direction
        and a predefined movement speed.
        """
        # In a real implementation, this would update the position based on direction and speed
        # For now, we'll just print a message to indicate the action
        print(f"Tank moving from {self._position} at direction {self._direction} degrees")
    
    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        This method would typically create a new projectile object at the tank's
        current position and direction.
        """
        # In a real implementation, this would create a projectile
        # For now, we'll just print a message to indicate the action
        print(f"Tank firing projectile from {self._position} at direction {self._direction} degrees")