"""
Projectile movement and interaction module for the tank battle game.

This module implements the projectile entity with movement and interaction capabilities.
"""

from typing import Optional
from tank_battle_game.collision import Collision


class Projectile:
    """Represents a projectile in the battle game."""
    
    def __init__(self, x: float = 0.0, y: float = 0.0) -> None:
        """Initialize the projectile with position.
        
        Args:
            x: Initial x coordinate of the projectile
            y: Initial y coordinate of the projectile
        """
        self.x: float = x
        self.y: float = y
        self.speed: float = 5.0
    
    def move(self) -> None:
        """Move the projectile in the game world.
        
        This method updates the projectile's position based on its movement logic.
        """
        # Simple movement logic - move forward in the current direction
        self.x += self.speed
    
    def interact(self) -> None:
        """Interact with the game environment.
        
        This method handles any interactions the projectile has with the game world,
        such as hitting obstacles or other entities.
        """
        # In a more complex implementation, this could check for collisions
        # or trigger effects when interacting with the environment
        pass
    
    def get_position(self) -> tuple[float, float]:
        """Get the current position of the projectile.
        
        Returns:
            tuple[float, float]: The (x, y) coordinates of the projectile
        """
        return (self.x, self.y)