"""
Tank entity module for the tank battle game.

This module defines the Tank class responsible for tank movement and firing logic.
"""

from typing import Tuple


class Tank:
    """
    Represents a tank in the battle game.
    
    This class handles tank movement and firing capabilities.
    """
    
    def __init__(self) -> None:
        """
        Initialize the tank with default position and direction.
        
        Sets up the tank's initial position at (0, 0) and facing right (90 degrees).
        """
        self._position: Tuple[float, float] = (0.0, 0.0)
        self._direction: float = 90.0  # Facing right in degrees
    
    def move(self) -> None:
        """
        Move the tank forward in its current direction.
        
        Updates the tank's position based on its current direction and speed.
        """
        # In a real implementation, this would calculate new position
        # based on direction, speed, and time elapsed
        pass
    
    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        This method would typically create a new projectile at the tank's position
        and set its initial trajectory based on the tank's direction.
        """
        # In a real implementation, this would create and launch a projectile
        pass