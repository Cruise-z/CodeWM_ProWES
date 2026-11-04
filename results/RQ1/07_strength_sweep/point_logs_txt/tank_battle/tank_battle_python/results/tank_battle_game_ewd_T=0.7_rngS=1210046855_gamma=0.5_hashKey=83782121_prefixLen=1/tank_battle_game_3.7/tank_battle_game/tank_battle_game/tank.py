"""
Tank entity module for the tank battle game.

This module defines the Tank class which handles tank movement and firing behavior.
"""

from typing import Tuple, Optional


class Tank:
    """Represents a tank entity in the game with movement and firing capabilities."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), 
                 direction: float = 0.0) -> None:
        """Initialize the tank with a position and direction.
        
        Args:
            position: The initial (x, y) coordinates of the tank.
            direction: The initial direction of the tank in degrees.
        """
        self._position = position
        self._direction = direction
        self._speed = 1.0
    
    def move(self, distance: float = 1.0) -> None:
        """Move the tank forward in its current direction.
        
        Args:
            distance: The distance to move forward.
        """
        # Simple movement logic - in a real game this would involve
        # trigonometric calculations for direction
        self._position = (
            self._position[0] + distance * self._speed,
            self._position[1] + distance * self._speed
        )
    
    def fire(self) -> Optional[Tuple[float, float]]:
        """Fire a projectile from the tank.
        
        Returns:
            The position from where the projectile was fired, or None if firing failed.
        """
        # In a more complex implementation, this would create a projectile
        # and return its initial position
        return self._position