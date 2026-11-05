"""
Projectile domain entity module for the tank battle game.

This module implements the Projectile class with movement and interaction capabilities.
"""

from typing import Optional
from tank_battle_game.collision import CollisionResult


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
        self.speed: float = 2.0  # Speed of the projectile
        
    def move(self) -> None:
        """
        Move the projectile forward in its current direction.
        """
        # Simple movement implementation - in a real game this would involve
        # trigonometric calculations based on direction
        self.x += self.speed * 0.1  # Example movement logic
        self.y += self.speed * 0.1  # Example movement logic
        
    def interact(self, collision_result: Optional[CollisionResult]) -> None:
        """
        Handle interaction when the projectile collides with something.
        
        Args:
            collision_result: Result of the collision detection
        """
        # In a real implementation, this might trigger explosions, damage, etc.
        # For now, we just print a message
        if collision_result:
            print(f"Projectile hit {collision_result}")