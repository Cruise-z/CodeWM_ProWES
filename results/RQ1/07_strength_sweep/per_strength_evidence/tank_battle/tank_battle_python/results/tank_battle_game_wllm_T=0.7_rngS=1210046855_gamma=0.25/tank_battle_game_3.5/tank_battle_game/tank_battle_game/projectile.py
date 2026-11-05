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
        # For simplicity, we're just printing a message here
        # In a real implementation, this would update the projectile's position
        print("Projectile moved")
    
    def interact(self) -> None:
        """Handle interactions between the projectile and the game environment.
        
        This method would typically check for collisions with other objects,
        trigger effects, or handle destruction of the projectile.
        """
        # For simplicity, we're just printing a message here
        # In a real implementation, this would contain interaction logic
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
    
    @velocity.setter
    def velocity(self, value: Tuple[float, float]) -> None:
        """Set the velocity of the projectile.
        
        Args:
            value: The new velocity as (vx, vy) components.
        """
        self._velocity = value