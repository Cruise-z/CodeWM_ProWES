"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interaction logic.
"""

from typing import Optional
from tank_battle_game.tank import Tank


class Projectile:
    """Represents a projectile in the battle game."""
    
    def __init__(self, x: float, y: float, direction: float) -> None:
        """
        Initialize the projectile with starting position and direction.
        
        Args:
            x (float): Initial x coordinate of the projectile.
            y (float): Initial y coordinate of the projectile.
            direction (float): Direction of the projectile's movement.
        """
        self._x: float = x
        self._y: float = y
        self._direction: float = direction
        self._speed: float = 2.0
    
    def move(self) -> None:
        """
        Move the projectile in its current direction.
        
        Updates the projectile's position based on its direction and speed.
        """
        # Move the projectile based on its direction and speed
        self._x += self._speed * self._direction
        self._y += self._speed * 0.5 * self._direction
    
    def interact(self) -> None:
        """
        Handle interactions of the projectile with the environment.
        
        This could include terrain interactions, enemy detection, etc.
        In this simple implementation, it just prints a message.
        """
        # Simple interaction - in a real game this would be more complex
        pass
    
    def get_position(self) -> tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            tuple[float, float]: The (x, y) coordinates of the projectile.
        """
        return (self._x, self._y)
    
    def is_off_screen(self) -> bool:
        """
        Check if the projectile is off-screen.
        
        Returns:
            bool: True if the projectile is off-screen, False otherwise.
        """
        # Simple boundary check - in a real game this would be more complex
        return self._x < 0 or self._x > 100 or self._y < 0 or self._y > 100