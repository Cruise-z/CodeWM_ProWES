"""
Projectile domain entity module for the tank battle game.

This module implements the projectile entity with movement and interaction capabilities.
"""

from typing import Tuple


class Projectile:
    """Represents a projectile in the battle game with movement and interaction capabilities."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), velocity: Tuple[float, float] = (0.0, 0.0)) -> None:
        """Initialize the projectile with a position and velocity.
        
        Args:
            position: The initial position of the projectile as (x, y) coordinates.
            velocity: The initial velocity of the projectile as (vx, vy) components.
        """
        self._position = position
        self._velocity = velocity
    
    def move(self) -> None:
        """Move the projectile based on its velocity.
        
        This method updates the projectile's position based on its current velocity.
        """
        # In a real implementation, this would update position based on velocity and time
        pass
    
    def interact(self) -> None:
        """Interact with the game environment.
        
        This method would handle interactions such as hitting objects or boundaries.
        """
        # In a real implementation, this would handle environmental interactions
        pass
    
    @property
    def position(self) -> Tuple[float, float]:
        """Get the current position of the projectile.
        
        Returns:
            The projectile's position as (x, y) coordinates.
        """
        return self._position
    
    @property
    def velocity(self) -> Tuple[float, float]:
        """Get the current velocity of the projectile.
        
        Returns:
            The projectile's velocity as (vx, vy) components.
        """
        return self._velocity