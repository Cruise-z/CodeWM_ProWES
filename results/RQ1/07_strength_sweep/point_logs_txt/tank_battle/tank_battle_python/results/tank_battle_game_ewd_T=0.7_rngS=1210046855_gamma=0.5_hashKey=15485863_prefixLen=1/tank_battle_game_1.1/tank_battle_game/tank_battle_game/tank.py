"""
Tank entity module for the tank battle game.

This module defines the Tank class which handles tank movement and firing logic.
"""

from typing import Tuple


class Tank:
    """Represents a tank in the battle game."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), 
                 direction: float = 0.0) -> None:
        """
        Initialize a tank with position and direction.
        
        Args:
            position: Initial position of the tank as (x, y) tuple
            direction: Initial direction of the tank in degrees
        """
        self._position = position
        self._direction = direction
    
    def move(self, distance: float = 1.0) -> None:
        """
        Move the tank forward or backward.
        
        Args:
            distance: Distance to move (positive for forward, negative for backward)
        """
        # Simple movement logic - in a real game this would involve trigonometry
        # and potentially collision detection
        x, y = self._position
        # Move along the direction vector (simplified)
        radian_direction = self._direction * 3.14159 / 180
        new_x = x + distance * 0.1 * radian_direction
        new_y = y + distance * 0.1 * radian_direction
        self._position = (new_x, new_y)
    
    def fire(self) -> bool:
        """
        Fire a projectile from the tank.
        
        Returns:
            bool: True if firing was successful, False otherwise
        """
        # In a real implementation, this would create a projectile object
        # and set its initial position and velocity based on tank's position and direction
        print("Tank fired a projectile!")
        return True
    
    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the tank.
        
        Returns:
            Tuple[float, float]: Current position as (x, y) tuple
        """
        return self._position
    
    def get_direction(self) -> float:
        """
        Get the current direction of the tank.
        
        Returns:
            float: Current direction in degrees
        """
        return self._direction
    
    def set_position(self, position: Tuple[float, float]) -> None:
        """
        Set the position of the tank.
        
        Args:
            position: New position as (x, y) tuple
        """
        self._position = position
    
    def set_direction(self, direction: float) -> None:
        """
        Set the direction of the tank.
        
        Args:
            direction: New direction in degrees
        """
        self._direction = direction