"""
Collision detection module for the tank battle game.

This module implements the Collision class with methods to detect
collisions between game objects.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class CollisionResult:
    """Represents the result of a collision detection."""
    
    def __init__(self, collided_object: str) -> None:
        """
        Initialize a collision result.
        
        Args:
            collided_object: String describing what was collided with
        """
        self.collided_object = collided_object
    
    def __str__(self) -> str:
        """String representation of the collision result."""
        return f"Collision with {self.collided_object}"


class Collision:
    """Handles collision detection between game objects."""
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        This constructor sets up the collision detection system.
        """
        pass
    
    def detect(self, tank: Tank, projectile: Projectile) -> Optional[CollisionResult]:
        """
        Detect if a projectile has collided with the tank.
        
        Args:
            tank: The tank object to check collision against
            projectile: The projectile object to check collision with
            
        Returns:
            A CollisionResult if a collision is detected, otherwise None
        """
        # Simple distance-based collision detection
        # In a real implementation, this would be more sophisticated
        distance_squared = (projectile.x - tank.x) ** 2 + (projectile.y - tank.y) ** 2
        collision_distance = 1.0  # Example collision threshold
        
        if distance_squared < collision_distance ** 2:
            return CollisionResult("tank")
        
        return None