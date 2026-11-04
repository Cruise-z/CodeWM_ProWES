"""
Projectile entity module for the tank battle game.

This module implements the projectile movement and interaction logic.
"""

from typing import Tuple


class Projectile:
    """
    Represents a projectile in the battle game.
    
    This class handles projectile movement and interaction with game elements.
    """

    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), velocity: Tuple[float, float] = (0.0, 0.0)) -> None:
        """
        Initialize the projectile with position and velocity.
        
        Args:
            position: The initial position of the projectile as (x, y) coordinates.
            velocity: The velocity of the projectile as (vx, vy) components.
        """
        self.position = position
        self.velocity = velocity

    def move(self) -> None:
        """
        Move the projectile based on its velocity.
        
        This method updates the projectile's position by adding its velocity
        to its current position.
        """
        # Update position based on velocity
        self.position = (
            self.position[0] + self.velocity[0],
            self.position[1] + self.velocity[1]
        )

    def interact(self) -> None:
        """
        Handle interactions between the projectile and environment.
        
        This method would typically handle things like hitting targets,
        bouncing off walls, or other environmental effects.
        """
        # In a real implementation, this would handle projectile interactions
        # such as hitting targets or boundaries
        pass