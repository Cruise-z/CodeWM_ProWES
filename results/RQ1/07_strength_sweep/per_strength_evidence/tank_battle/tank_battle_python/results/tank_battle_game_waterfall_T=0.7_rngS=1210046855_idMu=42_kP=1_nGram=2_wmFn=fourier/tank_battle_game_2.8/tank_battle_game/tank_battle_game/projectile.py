"""
Projectile entity module for the tank battle game.

This module implements the Projectile class which handles projectile movement
and interaction logic.
"""

from typing import Optional
from tank_battle_game.tank import Tank


class Projectile:
    """Represents a projectile fired from a tank with movement and interaction capabilities."""

    def __init__(self, x: float, y: float) -> None:
        """
        Initialize the projectile with starting position.
        
        Args:
            x (float): Initial x coordinate of the projectile.
            y (float): Initial y coordinate of the projectile.
        """
        self.x: float = x
        self.y: float = y
        self.speed: float = 5.0

    def move(self) -> None:
        """
        Move the projectile forward.
        
        Updates the projectile's position based on its speed in the current direction.
        """
        # Example movement logic - moving forward (in y-direction for simplicity)
        self.y += self.speed

    def interact(self) -> None:
        """
        Handle interactions when the projectile is active.
        
        In this basic implementation, the projectile might interact with environment
        or other objects. This could include triggering effects or changing behavior.
        """
        # Example interaction logic - could check boundaries or trigger effects
        pass

    def is_off_screen(self, screen_height: float = 100.0) -> bool:
        """
        Check if the projectile has moved off-screen.
        
        Args:
            screen_height (float): The height of the game screen.
            
        Returns:
            bool: True if the projectile is off-screen, False otherwise.
        """
        return self.y > screen_height

    def get_position(self) -> tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            tuple[float, float]: A tuple containing (x, y) coordinates.
        """
        return (self.x, self.y)