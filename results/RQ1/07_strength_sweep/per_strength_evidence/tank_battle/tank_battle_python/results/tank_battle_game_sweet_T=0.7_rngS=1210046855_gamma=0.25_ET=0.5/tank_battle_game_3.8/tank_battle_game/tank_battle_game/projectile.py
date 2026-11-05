"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interaction logic.
"""

from typing import Tuple


class Projectile:
    """
    Represents a projectile in the battle game.
    
    This class encapsulates the behavior of a projectile including movement and interaction capabilities.
    """
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), velocity: Tuple[float, float] = (0.0, 0.0)) -> None:
        """
        Initialize a projectile with a given position and velocity.
        
        Args:
            position: The initial (x, y) coordinates of the projectile.
            velocity: The initial (vx, vy) velocity components of the projectile.
        """
        self._position = position
        self._velocity = velocity
    
    def move(self) -> None:
        """
        Move the projectile based on its velocity.
        
        This method updates the projectile's position based on its current velocity.
        """
        # In a real implementation, this would calculate new position based on velocity
        # For now, we'll just print a message to indicate movement
        print(f"Projectile moved to position {self._position} with velocity {self._velocity}")
    
    def interact(self) -> None:
        """
        Handle interaction of the projectile with game elements.
        
        This method would typically check for collisions or other interactions,
        but for now it just prints a message.
        """
        print(f"Projectile at position {self._position} interacting with game elements")