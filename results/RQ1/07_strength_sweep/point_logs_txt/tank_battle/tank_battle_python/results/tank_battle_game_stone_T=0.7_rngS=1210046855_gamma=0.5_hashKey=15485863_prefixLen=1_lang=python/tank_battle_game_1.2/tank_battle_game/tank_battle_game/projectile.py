"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interaction logic.
"""

from typing import Tuple


class Projectile:
    """Represents a projectile in the battle game."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0),
                 velocity: Tuple[float, float] = (0.0, 0.0)) -> None:
        """
        Initialize a projectile with position and velocity.
        
        Args:
            position: Initial position of the projectile as (x, y) tuple
            velocity: Initial velocity of the projectile as (vx, vy) tuple
        """
        self._position = position
        self._velocity = velocity
    
    def move(self, time_delta: float = 1.0) -> None:
        """
        Move the projectile based on its velocity.
        
        Args:
            time_delta: Time elapsed since last move (default: 1.0)
        """
        x, y = self._position
        vx, vy = self._velocity
        
        # Update position based on velocity and time
        self._position = (x + vx * time_delta, y + vy * time_delta)
    
    def interact(self) -> bool:
        """
        Handle projectile interaction (e.g., hit detection, destruction).
        
        Returns:
            bool: True if interaction was successful, False otherwise
        """
        # In a real implementation, this would handle interactions
        # such as hitting targets or boundaries
        return True