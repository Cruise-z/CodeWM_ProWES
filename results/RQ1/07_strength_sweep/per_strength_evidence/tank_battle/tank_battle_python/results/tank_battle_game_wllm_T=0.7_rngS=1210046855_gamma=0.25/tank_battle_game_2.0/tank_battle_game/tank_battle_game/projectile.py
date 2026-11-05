"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement
and interaction logic.
"""

from typing import Optional
from tank_battle_game.tank import Tank


class Projectile:
    """Represents a projectile fired from a tank."""
    
    def __init__(self, x: float, y: float, direction: float) -> None:
        """Initialize the projectile with position and direction.
        
        Args:
            x: Initial x coordinate
            y: Initial y coordinate  
            direction: Direction of travel (in radians)
        """
        self.x: float = x
        self.y: float = y
        self.direction: float = direction
        self.speed: float = 5.0
    
    def move(self) -> None:
        """Move the projectile based on its direction and speed.
        
        Updates the projectile's position according to its current direction
        and speed.
        """
        self.x += self.speed * self.direction
        self.y += self.speed * self.direction
    
    def interact(self) -> None:
        """Handle interactions of the projectile with the game environment.
        
        This method could be extended to handle terrain effects, obstacles,
        or other environmental interactions.
        """
        # Placeholder for interaction logic
        # In a more complex game, this might check for collisions
        # with terrain, buildings, or other objects
        pass