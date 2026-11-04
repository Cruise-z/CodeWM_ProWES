"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interaction behaviors.
"""

from typing import Optional


class Projectile:
    """
    Projectile entity class representing a bullet fired from a tank.
    
    This class encapsulates the behavior of a projectile including movement and interaction with the environment.
    """
    
    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0, speed: float = 1.0) -> None:
        """
        Initialize a new projectile with optional starting position, direction, and speed.
        
        Args:
            x (float): Initial X coordinate of the projectile. Defaults to 0.0.
            y (float): Initial Y coordinate of the projectile. Defaults to 0.0.
            direction (float): Initial direction of the projectile in degrees. Defaults to 0.0.
            speed (float): Speed of the projectile. Defaults to 1.0.
        """
        self.x = x
        self.y = y
        self.direction = direction
        self.speed = speed
    
    def move(self, distance: float = 1.0) -> None:
        """
        Move the projectile forward.
        
        Args:
            distance (float): Distance to move forward. Defaults to 1.0.
        """
        # Simple movement logic - in a real implementation this would involve
        # trigonometric calculations based on direction
        self.x += distance * 0.1
        self.y += distance * 0.1
    
    def interact(self) -> Optional[str]:
        """
        Interact with the environment (e.g., hit something, disappear after time, etc.).
        
        Returns:
            Optional[str]: A message describing the interaction result, or None if no interaction occurs.
        """
        # In a more complex implementation, this might check for collisions or other environmental effects
        return "Projectile interacted with environment"