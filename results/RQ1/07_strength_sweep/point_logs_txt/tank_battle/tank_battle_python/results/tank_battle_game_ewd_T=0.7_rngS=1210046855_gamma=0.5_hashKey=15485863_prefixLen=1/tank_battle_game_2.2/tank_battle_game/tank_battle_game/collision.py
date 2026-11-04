"""
Collision detection module for the tank battle game.

This module implements the collision detection logic between game objects
such as tanks and projectiles.
"""

from dataclasses import dataclass
from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


@dataclass
class CollisionResult:
    """Represents the result of a collision detection operation."""
    collided: bool
    object_type: str
    impact_point_x: float
    impact_point_y: float


class Collision:
    """Handles collision detection between game objects."""
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up default parameters for collision detection.
        """
        self.collision_threshold = 1.0
    
    def detect(self, tank: Tank, projectile: Projectile) -> Optional[CollisionResult]:
        """
        Detect if a projectile has collided with the tank.
        
        Args:
            tank: The tank object to check collision against
            projectile: The projectile object to check collision with
            
        Returns:
            CollisionResult: Information about the collision if detected, 
            None otherwise
        """
        # Calculate distance between tank and projectile
        dx = projectile.x - tank.x
        dy = projectile.y - tank.y
        distance = (dx ** 2 + dy ** 2) ** 0.5
        
        # Check if collision occurred based on threshold
        if distance <= self.collision_threshold:
            return CollisionResult(
                collided=True,
                object_type="tank",
                impact_point_x=tank.x,
                impact_point_y=tank.y
            )
        
        return None