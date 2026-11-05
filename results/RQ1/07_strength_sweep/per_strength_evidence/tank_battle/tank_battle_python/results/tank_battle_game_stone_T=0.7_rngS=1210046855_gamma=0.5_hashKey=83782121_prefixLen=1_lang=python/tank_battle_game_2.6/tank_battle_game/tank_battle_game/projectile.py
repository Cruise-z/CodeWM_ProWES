"""
Projectile entity module for the tank battle game.

This module implements the Projectile class which handles projectile movement and interaction logic.
"""

from typing import Tuple
from tank_battle_game.tank import Tank


class Projectile:
    """Represents a projectile fired by a tank in the battle game."""
    
    def __init__(self, x: float, y: float) -> None:
        """Initialize the projectile with starting position.
        
        Args:
            x (float): The initial x coordinate of the projectile.
            y (float): The initial y coordinate of the projectile.
        """
        self._x: float = x
        self._y: float = y
        self._speed: float = 5.0  # Default speed of the projectile
        
    def move(self) -> None:
        """Move the projectile forward based on its speed.
        
        This method would typically update the projectile's position.
        For this implementation, we'll simulate movement by updating coordinates.
        """
        # In a real implementation, this would move the projectile forward
        # For now, we just print a message to indicate movement
        print("Projectile moving...")
        # Simulate movement by updating position
        self._y += self._speed
        
    def interact(self) -> None:
        """Handle interaction when the projectile collides or hits something.
        
        This method would typically trigger effects when the projectile interacts
        with targets or environment.
        """
        # In a real implementation, this might trigger explosions, damage, etc.
        # For now, we just print a message to indicate interaction
        print("Projectile interacted with target!")
        
    def get_position(self) -> Tuple[float, float]:
        """Get the current position of the projectile.
        
        Returns:
            Tuple[float, float]: The x and y coordinates of the projectile.
        """
        return (self._x, self._y)
        
    def set_position(self, x: float, y: float) -> None:
        """Set the position of the projectile.
        
        Args:
            x (float): The new x coordinate.
            y (float): The new y coordinate.
        """
        self._x = x
        self._y = y
        
    def get_speed(self) -> float:
        """Get the speed of the projectile.
        
        Returns:
            float: The speed of the projectile.
        """
        return self._speed
        
    def set_speed(self, speed: float) -> None:
        """Set the speed of the projectile.
        
        Args:
            speed (float): The new speed for the projectile.
        """
        self._speed = speed