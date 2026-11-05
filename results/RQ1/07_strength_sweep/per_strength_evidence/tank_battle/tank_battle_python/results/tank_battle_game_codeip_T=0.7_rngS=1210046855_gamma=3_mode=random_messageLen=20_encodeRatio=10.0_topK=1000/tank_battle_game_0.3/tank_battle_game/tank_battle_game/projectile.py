"""
Projectile domain entity module for the tank battle game.

This module implements the Projectile class which handles projectile movement
and interaction logic.
"""

from typing import Tuple


class Projectile:
    """Represents a projectile in the battle game with movement and interaction capabilities."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0),
                 velocity: Tuple[float, float] = (0.0, 0.0)) -> None:
        """
        Initialize a projectile with a position and velocity.
        
        Args:
            position: The initial (x, y) coordinates of the projectile
            velocity: The velocity vector (vx, vy) of the projectile
        """
        self._position = position
        self._velocity = velocity
    
    def move(self) -> None:
        """
        Move the projectile based on its current velocity.
        
        This method updates the projectile's position according to its velocity.
        In a real implementation, this would involve physics calculations.
        """
        # Update position based on velocity
        x, y = self._position
        vx, vy = self._velocity
        self._position = (x + vx, y + vy)
        print("Projectile moving")
    
    def interact(self) -> None:
        """
        Handle interactions of the projectile with other game elements.
        
        This method would typically check for collisions or other effects,
        but for this simple implementation we'll just print a message.
        """
        print("Projectile interacting with environment")
    
    @property
    def position(self) -> Tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            The (x, y) coordinates of the projectile
        """
        return self._position
    
    @property
    def velocity(self) -> Tuple[float, float]:
        """
        Get the current velocity of the projectile.
        
        Returns:
            The velocity vector (vx, vy) of the projectile
        """
        return self._velocity