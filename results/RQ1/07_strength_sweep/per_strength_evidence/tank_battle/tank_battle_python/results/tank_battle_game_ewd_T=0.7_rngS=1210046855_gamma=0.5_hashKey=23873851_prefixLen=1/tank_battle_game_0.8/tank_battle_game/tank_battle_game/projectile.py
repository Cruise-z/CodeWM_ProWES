"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interaction logic.
"""

from typing import Tuple


class Projectile:
    """Represents a projectile in the battle game."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), velocity: Tuple[float, float] = (0.0, 0.0)) -> None:
        """
        Initialize the projectile with position and velocity.
        
        Args:
            position: Initial position of the projectile as (x, y) coordinates.
            velocity: Initial velocity of the projectile as (vx, vy) components.
        """
        self.position = position
        self.velocity = velocity
    
    def move(self) -> None:
        """
        Move the projectile based on its velocity.
        
        This method updates the projectile's position according to its current velocity.
        """
        # Update position based on velocity
        self.position = (
            self.position[0] + self.velocity[0],
            self.position[1] + self.velocity[1]
        )
    
    def interact(self) -> None:
        """
        Handle interaction of the projectile with the environment.
        
        This method would contain logic for what happens when the projectile
        interacts with obstacles, targets, or other game elements.
        """
        # Placeholder implementation for projectile interaction
        # In a real implementation, this might check for collisions
        # or trigger effects when interacting with environment
        pass