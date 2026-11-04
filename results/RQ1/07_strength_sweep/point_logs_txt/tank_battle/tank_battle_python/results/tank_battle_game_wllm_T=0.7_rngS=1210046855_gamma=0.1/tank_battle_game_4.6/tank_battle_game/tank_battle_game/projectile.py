"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interaction logic.
"""

from typing import Tuple


class Projectile:
    """Represents a projectile fired from a tank in the battle game."""
    
    def __init__(self, x: float, y: float) -> None:
        """
        Initialize the projectile with starting position.
        
        Args:
            x (float): The initial x-coordinate of the projectile.
            y (float): The initial y-coordinate of the projectile.
        """
        self._x: float = x
        self._y: float = y
        self._velocity_x: float = 5.0
        self._velocity_y: float = 0.0
    
    def move(self) -> None:
        """
        Move the projectile based on its velocity.
        
        This method updates the projectile's position according to its current velocity.
        """
        self._x += self._velocity_x
        self._y += self._velocity_y
    
    def interact(self) -> None:
        """
        Handle interactions of the projectile with the environment.
        
        This method would contain logic for handling collisions with walls,
        obstacles, or other environmental factors.
        """
        # Example interaction logic - in a real implementation this might
        # involve checking boundaries, bouncing off walls, etc.
        # For now, we'll just simulate some basic interaction
        if self._x > 100.0:
            self._velocity_x = -self._velocity_x
        elif self._x < 0.0:
            self._velocity_x = -self._velocity_x
            
        if self._y > 100.0:
            self._velocity_y = -self._velocity_y
        elif self._y < 0.0:
            self._velocity_y = -self._velocity_y
    
    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            Tuple[float, float]: The current (x, y) position of the projectile.
        """
        return (self._x, self._y)
    
    def get_velocity(self) -> Tuple[float, float]:
        """
        Get the current velocity of the projectile.
        
        Returns:
            Tuple[float, float]: The current (velocity_x, velocity_y) of the projectile.
        """
        return (self._velocity_x, self._velocity_y)