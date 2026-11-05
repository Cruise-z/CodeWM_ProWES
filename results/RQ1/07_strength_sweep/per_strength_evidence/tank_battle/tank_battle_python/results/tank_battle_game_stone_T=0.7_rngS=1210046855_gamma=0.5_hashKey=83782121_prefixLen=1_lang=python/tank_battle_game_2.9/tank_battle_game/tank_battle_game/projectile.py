"""
Projectile domain entity module for the tank battle game.

This module implements the Projectile class which handles projectile movement and interaction logic.
"""

from typing import Tuple


class Projectile:
    """Represents a projectile in the battle game with movement and interaction capabilities."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), velocity: Tuple[float, float] = (0.0, 0.0)) -> None:
        """Initialize the projectile with a position and velocity.
        
        Args:
            position: The initial (x, y) position of the projectile.
            velocity: The initial (vx, vy) velocity of the projectile.
        """
        self._position = position
        self._velocity = velocity
    
    def move(self, time_delta: float = 1.0) -> None:
        """Move the projectile based on its velocity and the time delta.
        
        Args:
            time_delta: The time interval for the movement calculation.
        """
        # In a real implementation, this would update the projectile's position
        # based on its velocity and the given time delta
        new_x = self._position[0] + self._velocity[0] * time_delta
        new_y = self._position[1] + self._velocity[1] * time_delta
        self._position = (new_x, new_y)
        print(f"Projectile moved to position {self._position}")
    
    def interact(self) -> None:
        """Handle interactions of the projectile with the environment or other objects."""
        # In a real implementation, this could handle collisions, destruction, etc.
        print("Projectile interacted with environment")
    
    @property
    def position(self) -> Tuple[float, float]:
        """Get the current position of the projectile.
        
        Returns:
            The (x, y) position of the projectile.
        """
        return self._position
    
    @property
    def velocity(self) -> Tuple[float, float]:
        """Get the current velocity of the projectile.
        
        Returns:
            The (vx, vy) velocity of the projectile.
        """
        return self._velocity