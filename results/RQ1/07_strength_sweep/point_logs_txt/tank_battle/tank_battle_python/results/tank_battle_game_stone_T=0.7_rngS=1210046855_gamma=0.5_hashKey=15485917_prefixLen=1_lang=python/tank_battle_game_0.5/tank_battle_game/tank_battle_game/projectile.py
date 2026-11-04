"""
Projectile movement and interaction module for the tank battle game.

This module defines the Projectile class which handles projectile movement
and interaction logic.
"""

from typing import Tuple


class Projectile:
    """
    Represents a projectile in the battle game.
    
    This class encapsulates the behavior of a projectile including movement
    and interaction with other game objects.
    """

    def __init__(self, position: Tuple[float, float] = (0.0, 0.0),
                 velocity: Tuple[float, float] = (0.0, 0.0)) -> None:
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
        Move the projectile based on its velocity.
        
        Updates the projectile's position according to its current velocity.
        """
        # In a real implementation, this would update position based on velocity
        # but for now we'll just print a message
        print("Projectile moved")

    def interact(self) -> None:
        """
        Handle interactions of the projectile with other game objects.
        
        This method would typically check for collisions or other interactions
        with tanks, obstacles, etc.
        """
        print("Projectile interacted with environment")