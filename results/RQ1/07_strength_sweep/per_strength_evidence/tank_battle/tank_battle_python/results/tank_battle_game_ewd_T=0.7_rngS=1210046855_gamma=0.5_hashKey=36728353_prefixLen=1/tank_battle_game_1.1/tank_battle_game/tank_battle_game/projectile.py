"""
Projectile movement and interaction module for the tank battle game.

This module implements the projectile entity with movement and interaction capabilities.
"""

from typing import Tuple


class Projectile:
    """Represents a projectile in the battle game."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0),
                 velocity: Tuple[float, float] = (0.0, 0.0)) -> None:
        """
        Initialize the projectile with a position and velocity.
        
        Args:
            position: The (x, y) coordinates of the projectile's position.
            velocity: The (vx, vy) velocity components of the projectile.
        """
        self._position = position
        self._velocity = velocity
    
    def move(self, time_delta: float = 1.0) -> None:
        """
        Move the projectile based on its velocity and time delta.
        
        Args:
            time_delta: The time interval for movement calculation.
        """
        x, y = self._position
        vx, vy = self._velocity
        self._position = (x + vx * time_delta, y + vy * time_delta)
    
    def interact(self) -> None:
        """
        Handle interactions with the environment.
        
        This method would typically check for collisions with terrain,
        other objects, or apply physics effects.
        """
        # In a full implementation, this would handle environmental interactions
        pass
    
    @property
    def position(self) -> Tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            The (x, y) coordinates of the projectile.
        """
        return self._position
    
    @property
    def velocity(self) -> Tuple[float, float]:
        """
        Get the current velocity of the projectile.
        
        Returns:
            The (vx, vy) velocity components of the projectile.
        """
        return self._velocity