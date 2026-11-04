"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interaction behavior.
"""

from typing import Tuple, Optional


class Projectile:
    """Represents a projectile entity in the game with movement and interaction capabilities."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0),
                 velocity: Tuple[float, float] = (0.0, 0.0)) -> None:
        """Initialize the projectile with a position and velocity.
        
        Args:
            position: The initial (x, y) coordinates of the projectile.
            velocity: The initial velocity (vx, vy) of the projectile.
        """
        self._position = position
        self._velocity = velocity
        self._speed = 2.0
    
    def move(self) -> None:
        """Update the projectile's position based on its velocity."""
        # Update position using velocity
        self._position = (
            self._position[0] + self._velocity[0] * self._speed,
            self._position[1] + self._velocity[1] * self._speed
        )
    
    def interact(self) -> Optional[Tuple[float, float]]:
        """Handle interactions of the projectile with the environment.
        
        Returns:
            The position where interaction occurred, or None if no interaction.
        """
        # In a more complex implementation, this could handle collisions
        # or other environmental interactions
        return self._position