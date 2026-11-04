"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interaction logic.
"""

from typing import Tuple


class Projectile:
    """Represents a projectile in the battle game with movement and interaction capabilities."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), direction: float = 0.0) -> None:
        """
        Initialize the projectile with a position and direction.
        
        Args:
            position: The initial (x, y) position of the projectile.
            direction: The initial direction the projectile is moving in degrees.
        """
        self._position = position
        self._direction = direction
    
    def move(self) -> None:
        """
        Move the projectile forward based on its current direction.
        
        This method updates the projectile's position according to its current direction
        and a predefined movement speed.
        """
        # In a real implementation, this would update the position based on direction and speed
        # For now, we'll just print a message to indicate the action
        print("Projectile moved")
    
    def interact(self) -> None:
        """
        Handle interactions of the projectile with the game environment.
        
        This method would typically check for collisions, apply effects, or handle
        other interactions the projectile might have during its flight.
        """
        # In a real implementation, this would handle interactions like hitting targets
        # For now, we'll just print a message to indicate the action
        print("Projectile interacted with environment")
    
    @property
    def position(self) -> Tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            The (x, y) position of the projectile.
        """
        return self._position
    
    @property
    def direction(self) -> float:
        """
        Get the current direction of the projectile.
        
        Returns:
            The direction the projectile is moving in degrees.
        """
        return self._direction