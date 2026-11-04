"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interaction logic.
"""

from typing import Optional
from tank_battle_game.collision import Collision


class Projectile:
    """Represents a projectile in the battle game."""
    
    def __init__(self, x: float, y: float, direction: float) -> None:
        """
        Initialize the projectile with position and direction.
        
        Args:
            x (float): Initial x coordinate of the projectile.
            y (float): Initial y coordinate of the projectile.
            direction (float): Direction of the projectile movement.
        """
        self._x: float = x
        self._y: float = y
        self._direction: float = direction
        self._speed: float = 2.0
    
    def move(self) -> None:
        """
        Move the projectile in its current direction.
        
        This method updates the projectile's position based on its direction and speed.
        """
        # Update position based on direction and speed
        self._x += self._speed * self._direction
        self._y += self._speed * 0.5 * self._direction
    
    def interact(self) -> None:
        """
        Handle interactions of the projectile with the environment.
        
        This method could be extended to handle various environmental interactions
        like hitting walls, terrain, etc.
        """
        # In a more complex game, this might check boundaries or other objects
        # For now, we just ensure the projectile continues moving
        pass
    
    def get_position(self) -> tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            tuple[float, float]: A tuple containing (x, y) coordinates.
        """
        return (self._x, self._y)
    
    def is_off_screen(self, screen_width: float = 100.0, screen_height: float = 100.0) -> bool:
        """
        Check if the projectile is off-screen.
        
        Args:
            screen_width (float): Width of the game screen.
            screen_height (float): Height of the game screen.
            
        Returns:
            bool: True if projectile is off-screen, False otherwise.
        """
        return (self._x < 0 or self._x > screen_width or 
                self._y < 0 or self._y > screen_height)
    
    def get_direction(self) -> float:
        """
        Get the direction of the projectile.
        
        Returns:
            float: The direction of the projectile.
        """
        return self._direction