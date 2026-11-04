"""
Projectile movement and interaction module for the tank battle game.

This module implements the projectile entity with movement and interaction capabilities.
"""

from typing import Tuple


class Projectile:
    """Represents a projectile fired from a tank in the battle game."""
    
    def __init__(self, x: float, y: float) -> None:
        """
        Initialize the projectile with starting position.
        
        Args:
            x (float): Initial x-coordinate of the projectile.
            y (float): Initial y-coordinate of the projectile.
        """
        self.x: float = x
        self.y: float = y
        self.velocity_x: float = 1.0
        self.velocity_y: float = 1.0
    
    def move(self) -> None:
        """
        Move the projectile in the game world.
        
        This method updates the projectile's position based on its velocity.
        """
        # Update position based on velocity
        self.x += self.velocity_x
        self.y += self.velocity_y
    
    def interact(self) -> None:
        """
        Handle interactions of the projectile with the game environment.
        
        This method could implement behaviors like terrain interaction,
        enemy detection, or other environmental effects.
        """
        # In a more complex implementation, this might check for
        # collisions with terrain, enemies, or other game objects
        # For now, we'll just simulate a simple interaction
        pass
    
    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            Tuple[float, float]: A tuple containing the x and y coordinates.
        """
        return (self.x, self.y)