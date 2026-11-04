"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interaction logic.
"""

from typing import Optional
from tank_battle_game.tank import Tank


class Projectile:
    """Represents a projectile fired from a tank in the battle game."""
    
    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0) -> None:
        """
        Initialize a projectile with position and direction.
        
        Args:
            x: X coordinate of the projectile's position
            y: Y coordinate of the projectile's position
            direction: Direction the projectile is moving in degrees
        """
        self.x: float = x
        self.y: float = y
        self.direction: float = direction
        self.speed: float = 2.0
        
    def move(self) -> None:
        """
        Move the projectile forward based on its direction and speed.
        """
        # Simple movement logic - in a real game this would involve trigonometry
        # to calculate new position based on direction
        self.x += self.speed * 0.1
        self.y += self.speed * 0.1
        
    def interact(self) -> Optional[Tank]:
        """
        Handle interaction of the projectile with other game objects.
        
        Returns:
            The tank that was hit by the projectile, or None if no interaction occurred
        """
        # In a more complex game, this would check for collisions with tanks, walls, etc.
        # For now, we'll just return None to indicate no interaction
        return None