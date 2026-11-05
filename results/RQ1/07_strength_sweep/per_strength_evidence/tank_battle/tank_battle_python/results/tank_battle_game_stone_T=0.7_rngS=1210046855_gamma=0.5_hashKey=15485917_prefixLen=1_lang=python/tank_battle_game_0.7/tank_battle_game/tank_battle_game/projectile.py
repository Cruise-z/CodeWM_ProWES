"""
Projectile entity module for the tank battle game.

This module defines the Projectile class responsible for projectile movement and interaction behavior.
"""

from typing import Tuple


class Projectile:
    """
    Represents a projectile in the battle game.
    
    This class encapsulates the behavior of a projectile including movement and interaction capabilities.
    """

    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), velocity: Tuple[float, float] = (0.0, 0.0)) -> None:
        """
        Initialize the projectile with position and velocity.
        
        Args:
            position: The initial (x, y) coordinates of the projectile.
            velocity: The initial (vx, vy) velocity components of the projectile.
        """
        self._position = position
        self._velocity = velocity

    def move(self) -> None:
        """
        Move the projectile based on its current velocity.
        
        This method updates the projectile's position according to its current velocity.
        """
        # In a real implementation, this would update position based on velocity
        # For now, we'll just print a message to indicate movement
        print(f"Projectile moving at position {self._position} with velocity {self._velocity}")

    def interact(self) -> None:
        """
        Handle interactions of the projectile with the environment.
        
        This method would typically handle collisions, terrain effects, or other environmental interactions.
        """
        # In a real implementation, this would handle various interactions
        # For now, we'll just print a message to indicate interaction
        print("Projectile interacting with environment")