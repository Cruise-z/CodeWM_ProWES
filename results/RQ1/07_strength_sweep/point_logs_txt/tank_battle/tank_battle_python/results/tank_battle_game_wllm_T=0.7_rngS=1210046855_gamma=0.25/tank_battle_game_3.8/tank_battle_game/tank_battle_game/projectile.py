"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interaction behaviors.
"""

from typing import Tuple


class Projectile:
    """Represents a projectile entity in the game with movement and interaction capabilities."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), velocity: Tuple[float, float] = (0.0, 0.0)) -> None:
        """Initialize the projectile with a position and velocity.
        
        Args:
            position: The initial position of the projectile as (x, y) coordinates.
            velocity: The initial velocity of the projectile as (vx, vy) components.
        """
        self._position = position
        self._velocity = velocity
    
    def move(self) -> None:
        """Move the projectile based on its current velocity.
        
        This method updates the projectile's position based on its velocity.
        """
        # In a real implementation, this would update position based on velocity
        # and time delta
        pass
    
    def interact(self) -> None:
        """Interact with the game environment.
        
        This method would handle interactions such as hitting walls, tanks, or other objects.
        """
        # In a real implementation, this would contain logic for environmental interactions
        pass