"""
Projectile domain entity module for the tank battle game.

This module implements the projectile entity with movement and interaction capabilities.
"""

from typing import Tuple


class Projectile:
    """Represents a projectile in the battle game with movement and interaction capabilities."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), 
                 velocity: Tuple[float, float] = (0.0, 0.0)) -> None:
        """Initialize the projectile with a position and velocity.
        
        Args:
            position: The initial (x, y) coordinates of the projectile.
            velocity: The initial (vx, vy) velocity components of the projectile.
        """
        self._position = position
        self._velocity = velocity
    
    def move(self) -> None:
        """Move the projectile based on its velocity.
        
        This method updates the projectile's position based on its current velocity.
        In a real implementation, this would involve physics calculations.
        """
        # Update position based on velocity
        # In a real game, this would include acceleration, friction, etc.
        x, y = self._position
        vx, vy = self._velocity
        self._position = (x + vx, y + vy)
    
    def interact(self) -> None:
        """Handle interactions of the projectile.
        
        This method would typically check for collisions or other game events
        related to the projectile.
        """
        # Placeholder for interaction logic
        # In a real game, this might check for collisions with tanks, walls, etc.
        pass