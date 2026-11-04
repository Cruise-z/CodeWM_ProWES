"""
Projectile domain entity module for the tank battle game.

This module implements the Projectile class which handles projectile movement and interaction logic.
"""

from typing import Tuple


class Projectile:
    """Represents a projectile in the battle game with movement and interaction capabilities."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), velocity: Tuple[float, float] = (0.0, 0.0)) -> None:
        """
        Initialize the projectile with a position and velocity.
        
        Args:
            position: The initial (x, y) coordinates of the projectile.
            velocity: The initial (vx, vy) velocity components of the projectile.
        """
        self._position = position
        self._velocity = velocity
    
    def move(self) -> None:
        """
        Move the projectile based on its current velocity.
        
        This method updates the projectile's position according to its velocity.
        """
        # In a real implementation, this would calculate new position based on velocity
        # For now, we'll just print a message to indicate movement
        print("Projectile moved")
    
    def interact(self) -> None:
        """
        Handle interactions of the projectile with the environment.
        
        This method would typically check for collisions with walls, tanks, or other objects
        and handle the appropriate responses (e.g., bouncing, destruction).
        """
        # In a real implementation, this would contain logic for environmental interactions
        # For now, we'll just print a message to indicate interaction
        print("Projectile interacted with environment")