"""
Projectile movement and interaction module for the tank battle game.

This module implements the Projectile class which handles projectile movement
and interaction with the game environment.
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
        # In a real implementation, this would update position based on velocity
        # For now, we'll just print a message to indicate movement
        print("Projectile moved")
    
    def interact(self) -> None:
        """
        Handle interaction with the game environment.
        
        This method would typically check for collisions with walls or other objects
        and respond accordingly (e.g., bounce, disappear).
        """
        # In a real implementation, this would handle environmental interactions
        # For now, we'll just print a message to indicate interaction
        print("Projectile interacted with environment")
    
    @property
    def position(self) -> Tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            The (x, y) coordinates of the projectile.
        """
        return self._position
    
    @property
    def velocity(self) -> Tuple[float, float]:
        """
        Get the current velocity of the projectile.
        
        Returns:
            The (vx, vy) velocity components of the projectile.
        """
        return self._velocity