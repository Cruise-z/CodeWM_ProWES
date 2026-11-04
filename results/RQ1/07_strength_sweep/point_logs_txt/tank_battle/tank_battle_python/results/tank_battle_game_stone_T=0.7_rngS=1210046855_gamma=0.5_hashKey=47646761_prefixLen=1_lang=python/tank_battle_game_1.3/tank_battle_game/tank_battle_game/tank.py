"""
Tank domain entity module for the tank battle game.

This module implements the tank movement and firing behavior,
which are core domain entities in the game.
"""

from typing import Tuple


class Tank:
    """
    Tank domain entity representing a player-controlled vehicle in the game.
    
    This class encapsulates the tank's position, direction, and behavior
    such as movement and firing capabilities.
    """
    
    def __init__(self) -> None:
        """
        Initialize the tank with default position and direction.
        
        Sets up the tank's initial state including position at (0, 0)
        and facing upwards (0 degrees).
        """
        self._position: Tuple[float, float] = (0.0, 0.0)
        self._direction: float = 0.0  # In degrees
    
    def move(self) -> None:
        """
        Move the tank forward in its current direction.
        
        Updates the tank's position based on its current direction
        and a fixed movement speed.
        """
        # Simple movement logic - in a real implementation this would
        # involve physics calculations and boundary checking
        x, y = self._position
        # Move 1 unit forward in the current direction
        # Convert degrees to radians for trigonometric functions
        import math
        rad = math.radians(self._direction)
        new_x = x + math.cos(rad)
        new_y = y + math.sin(rad)
        self._position = (new_x, new_y)
    
    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        This method would typically create a new projectile object
        at the tank's current position and direction.
        """
        # In a full implementation, this would create and launch
        # a projectile from the tank's current position and direction
        pass
    
    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the tank.
        
        Returns:
            Tuple[float, float]: The (x, y) coordinates of the tank.
        """
        return self._position
    
    def set_position(self, position: Tuple[float, float]) -> None:
        """
        Set the position of the tank.
        
        Args:
            position: The new (x, y) coordinates for the tank.
        """
        self._position = position
    
    def get_direction(self) -> float:
        """
        Get the current direction the tank is facing.
        
        Returns:
            float: The direction in degrees.
        """
        return self._direction
    
    def set_direction(self, direction: float) -> None:
        """
        Set the direction the tank is facing.
        
        Args:
            direction: The new direction in degrees.
        """
        self._direction = direction