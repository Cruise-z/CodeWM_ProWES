"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interaction logic.
"""

from typing import Tuple


class Projectile:
    """Represents a projectile in the battle game."""

    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), velocity: Tuple[float, float] = (0.0, 0.0)) -> None:
        """
        Initialize the projectile with position and velocity.
        
        Args:
            position: Initial position of the projectile as (x, y) coordinates.
            velocity: Initial velocity of the projectile as (vx, vy) components.
        """
        self._position = position
        self._velocity = velocity
    
    def move(self) -> None:
        """
        Move the projectile.
        
        This method updates the projectile's position based on its velocity.
        """
        # Update position based on velocity
        x, y = self._position
        vx, vy = self._velocity
        self._position = (x + vx, y + vy)
    
    def interact(self) -> None:
        """
        Interact with the environment.
        
        This method would contain the logic for how the projectile interacts
        with the game world, such as hitting obstacles or other entities.
        """
        # Placeholder implementation - in a real game this would handle interactions
        pass