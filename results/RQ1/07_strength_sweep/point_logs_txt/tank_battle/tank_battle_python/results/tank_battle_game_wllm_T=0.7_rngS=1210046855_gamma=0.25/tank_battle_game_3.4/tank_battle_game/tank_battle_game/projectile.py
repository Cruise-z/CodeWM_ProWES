"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interaction logic.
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
        In a more complex implementation, this might involve physics calculations.
        """
        # For simplicity, we'll just print a message indicating movement
        # In a real implementation, this would update self._position
        print("Projectile moved")
    
    def interact(self) -> None:
        """Interact with the game environment.
        
        This method handles interactions such as collisions with objects or boundaries.
        In a more complex implementation, this might involve checking against game entities.
        """
        # For simplicity, we'll just print a message indicating interaction
        # In a real implementation, this would handle environmental interactions
        print("Projectile interacted with environment")
    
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