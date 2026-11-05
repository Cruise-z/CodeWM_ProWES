"""
Projectile entity module for the tank battle game.

This module implements the Projectile class with movement and interaction capabilities.
"""

from typing import Tuple


class Projectile:
    """Represents a projectile fired from a tank in the battle game."""

    def __init__(self, x: float, y: float) -> None:
        """
        Initialize the projectile with starting position.
        
        Args:
            x (float): Initial x-coordinate of the projectile.
            y (float): Initial y-coordinate of the projectile.
        """
        self._x: float = x
        self._y: float = y
        self._velocity_x: float = 5.0
        self._velocity_y: float = 0.0

    def move(self) -> None:
        """
        Move the projectile based on its velocity.
        
        This method updates the projectile's position according to its velocity.
        """
        self._x += self._velocity_x
        self._y += self._velocity_y

    def interact(self) -> None:
        """
        Handle interactions of the projectile with the game environment.
        
        This method can be extended to handle terrain effects, obstacles, etc.
        """
        # In a more complex implementation, this might modify velocity
        # or trigger other environmental interactions
        pass

    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            Tuple[float, float]: Current (x, y) position of the projectile.
        """
        return (self._x, self._y)

    def is_out_of_bounds(self, max_x: float, max_y: float) -> bool:
        """
        Check if the projectile is out of game bounds.
        
        Args:
            max_x (float): Maximum x-coordinate allowed.
            max_y (float): Maximum y-coordinate allowed.
            
        Returns:
            bool: True if projectile is out of bounds, False otherwise.
        """
        return self._x < 0 or self._x > max_x or self._y < 0 or self._y > max_y