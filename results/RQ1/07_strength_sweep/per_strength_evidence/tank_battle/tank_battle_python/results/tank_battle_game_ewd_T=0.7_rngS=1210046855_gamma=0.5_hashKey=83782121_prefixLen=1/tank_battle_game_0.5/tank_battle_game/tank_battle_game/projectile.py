"""
Projectile movement and interaction module for the tank battle game.

This module implements the Projectile class which handles projectile movement
and interactions within the game environment.
"""

from typing import Tuple


class Projectile:
    """Represents a projectile in the battle game with movement and interaction capabilities."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), direction: float = 0.0) -> None:
        """
        Initialize the projectile with a position and direction.
        
        Args:
            position: The initial (x, y) coordinates of the projectile.
            direction: The initial direction of the projectile in degrees.
        """
        self._position = position
        self._direction = direction
    
    def move(self) -> None:
        """
        Move the projectile forward based on its current direction.
        
        This method updates the projectile's position according to its direction.
        """
        # In a real implementation, this would calculate new position based on direction and speed
        # For now, we'll just print a message to indicate movement
        print("Projectile moved")
    
    def interact(self) -> None:
        """
        Handle interactions of the projectile with the environment.
        
        This method would typically check for collisions with walls or other objects
        and handle the appropriate responses (e.g., bouncing, stopping).
        """
        # In a real implementation, this would check for environmental interactions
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
    def direction(self) -> float:
        """
        Get the current direction of the projectile.
        
        Returns:
            The direction of the projectile in degrees.
        """
        return self._direction