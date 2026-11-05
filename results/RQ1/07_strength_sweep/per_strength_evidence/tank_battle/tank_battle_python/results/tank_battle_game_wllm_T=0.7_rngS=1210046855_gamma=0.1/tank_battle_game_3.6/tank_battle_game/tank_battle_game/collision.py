"""
Collision detection module for the tank battle game.

This module implements the collision detection logic between game entities.
"""

from typing import Tuple
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game entities."""
    
    def __init__(self) -> None:
        """Initialize the collision detector with default settings."""
        self.collision_threshold: float = 1.0
    
    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """
        Detect if a projectile has collided with the tank.
        
        Args:
            tank (Tank): The tank entity to check collision against.
            projectile (Projectile): The projectile entity to check collision with.
            
        Returns:
            bool: True if a collision is detected, False otherwise.
        """
        # Get positions of both entities
        tank_pos: Tuple[float, float] = (tank.x, tank.y)
        proj_pos: Tuple[float, float] = projectile.get_position()
        
        # Calculate distance between tank and projectile
        dx: float = tank_pos[0] - proj_pos[0]
        dy: float = tank_pos[1] - proj_pos[1]
        distance_squared: float = dx * dx + dy * dy
        
        # Compare with collision threshold squared to avoid sqrt calculation
        return distance_squared <= self.collision_threshold * self.collision_threshold