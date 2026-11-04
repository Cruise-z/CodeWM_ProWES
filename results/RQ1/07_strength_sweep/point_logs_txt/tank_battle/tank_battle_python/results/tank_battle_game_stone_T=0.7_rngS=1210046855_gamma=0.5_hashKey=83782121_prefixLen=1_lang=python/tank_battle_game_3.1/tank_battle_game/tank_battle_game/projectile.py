"""
Projectile domain entity module for the tank battle game.

This module implements the Projectile class with movement and interaction capabilities.
"""

from typing import Tuple


class Projectile:
    """Represents a projectile in the battle game with movement and interaction capabilities."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), velocity: Tuple[float, float] = (0.0, 0.0)) -> None:
        """Initialize the projectile with a position and velocity.
        
        Args:
            position: The initial (x, y) coordinates of the projectile.
            velocity: The initial (vx, vy) velocity components of the projectile.
        """
        self._position = position
        self._velocity = velocity
    
    def move(self, time_delta: float = 1.0) -> None:
        """Move the projectile based on its velocity.
        
        Args:
            time_delta: The time step for the movement calculation.
        """
        x, y = self._position
        vx, vy = self._velocity
        
        # Update position based on velocity and time
        new_x = x + vx * time_delta
        new_y = y + vy * time_delta
        
        self._position = (new_x, new_y)
        print(f"Projectile moved to position {self._position}")
    
    def interact(self) -> None:
        """Handle interactions of the projectile with the environment or other objects."""
        # In a more complete implementation, this could check for collisions
        # or trigger effects when the projectile interacts with something
        print("Projectile interacted with environment")