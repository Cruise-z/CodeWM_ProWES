"""
Tank domain entity module for the tank battle game.

This module implements the Tank class which handles tank movement
and firing functionality.
"""

from typing import Tuple


class Tank:
    """Represents a tank in the battle game."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), 
                 direction: float = 0.0) -> None:
        """
        Initialize a tank with position and direction.
        
        Args:
            position: The (x, y) coordinates of the tank's position.
            direction: The direction the tank is facing in degrees.
        """
        self._position = position
        self._direction = direction
    
    def move(self) -> None:
        """
        Move the tank forward.
        
        This method would typically update the tank's position based on
        its current direction and speed.
        """
        # In a more complete implementation, this would update position
        # based on direction and speed
        pass
    
    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        This method would typically create a new projectile at the tank's
        position and direction.
        """
        # In a more complete implementation, this would create a projectile
        # at the tank's current position and direction
        pass
    
    @property
    def position(self) -> Tuple[float, float]:
        """
        Get the tank's current position.
        
        Returns:
            The (x, y) coordinates of the tank's position.
        """
        return self._position
    
    @property
    def direction(self) -> float:
        """
        Get the tank's current direction.
        
        Returns:
            The direction the tank is facing in degrees.
        """
        return self._direction