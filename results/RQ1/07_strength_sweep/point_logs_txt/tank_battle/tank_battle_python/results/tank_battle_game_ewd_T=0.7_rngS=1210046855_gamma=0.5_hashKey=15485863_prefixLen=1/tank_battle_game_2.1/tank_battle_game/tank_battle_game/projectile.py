"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement
and interaction logic.
"""

from typing import Optional
from tank_battle_game.collision import CollisionResult


class Projectile:
    """Represents a projectile fired from a tank."""
    
    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0) -> None:
        """
        Initialize a projectile with position and direction.
        
        Args:
            x: X coordinate of the projectile's position
            y: Y coordinate of the projectile's position
            direction: Direction the projectile is moving in degrees
        """
        self.x = x
        self.y = y
        self.direction = direction
        self.speed = 2.0
        
    def move(self) -> None:
        """
        Move the projectile forward in its current direction.
        """
        # Simple movement logic - in a real game this would involve trigonometry
        # and more complex physics
        self.x += self.speed * 0.1  # Move 10% of speed in x direction
        self.y += self.speed * 0.1  # Move 10% of speed in y direction
        
    def interact(self, collision_result: CollisionResult) -> None:
        """
        Handle interaction when projectile collides with something.
        
        Args:
            collision_result: Information about the collision that occurred
        """
        # Simple interaction - in a real game this would involve damage calculation
        # and other game mechanics
        pass