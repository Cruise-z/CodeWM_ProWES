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
        
        This method updates the projectile's position by adding its velocity to its current position.
        """
        self._x += self._velocity_x
        self._y += self._velocity_y
    
    def interact(self) -> None:
        """
        Handle interactions of the projectile with the environment.
        
        This method would contain logic for handling collisions with walls,
        boundaries, or other environmental elements.
        """
        # Example interaction logic - in a real implementation this might involve
        # checking against game boundaries and bouncing/reversing direction
        if self._x > 100.0:  # Simple boundary check
            self._velocity_x = -self._velocity_x  # Bounce off right wall
            
        if self._y > 100.0:  # Simple boundary check
            self._velocity_y = -self._velocity_y  # Bounce off top wall
    
    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            Tuple[float, float]: A tuple containing the x and y coordinates of the projectile.
        """
        return (self._x, self._y)