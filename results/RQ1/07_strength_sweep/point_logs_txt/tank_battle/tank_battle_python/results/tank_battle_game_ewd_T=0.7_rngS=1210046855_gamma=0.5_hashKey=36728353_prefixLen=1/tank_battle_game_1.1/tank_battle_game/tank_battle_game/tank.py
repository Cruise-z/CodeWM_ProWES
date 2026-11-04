"""
Tank domain entity module for the tank battle game.

This module implements the tank entity with movement and firing capabilities.
"""

from typing import Tuple


class Tank:
    """Represents a tank in the battle game."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), 
                 direction: float = 0.0) -> None:
        """
        Initialize the tank with a position and direction.
        
        Args:
            position: The (x, y) coordinates of the tank's position.
            direction: The direction the tank is facing in degrees.
        """
        self._position = position
        self._direction = direction
    
    def move(self, distance: float = 1.0) -> None:
        """
        Move the tank forward by the specified distance.
        
        Args:
            distance: The distance to move forward.
        """
        # Simplified movement logic - in a real game this would involve
        # trigonometric calculations based on direction
        x, y = self._position
        self._position = (x + distance, y)
    
    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        This method would typically create a new projectile object
        at the tank's current position and direction.
        """
        # In a full implementation, this would create a projectile
        # at the tank's position and heading
        pass
    
    @property
    def position(self) -> Tuple[float, float]:
        """
        Get the current position of the tank.
        
        Returns:
            The (x, y) coordinates of the tank.
        """
        return self._position
    
    @property
    def direction(self) -> float:
        """
        Get the current direction of the tank.
        
        Returns:
            The direction the tank is facing in degrees.
        """
        return self._direction