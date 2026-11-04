"""
Projectile domain entity module for the tank battle game.

This module implements the projectile entity with movement and interaction capabilities.
"""

from typing import Tuple


class Projectile:
    """Represents a projectile in the battle game."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0),
                 velocity: Tuple[float, float] = (0.0, 0.0)) -> None:
        """
        Initialize a projectile with position and velocity.
        
        Args:
            position: Initial position of the projectile as (x, y) coordinates.
            velocity: Initial velocity of the projectile as (vx, vy) components.
        """
        self._position = position
        self._velocity = velocity
    
    def move(self) -> None:
        """
        Move the projectile based on its velocity.
        
        Updates the projectile's position according to its velocity.
        """
        # Update position based on velocity
        x, y = self._position
        vx, vy = self._velocity
        self._position = (x + vx, y + vy)
    
    def interact(self) -> None:
        """
        Handle interactions of the projectile.
        
        This method would typically handle collisions or other interactions
        with game objects like tanks or obstacles.
        """
        # In a real implementation, this would include interaction logic
        # such as collision detection with targets or environment
        pass