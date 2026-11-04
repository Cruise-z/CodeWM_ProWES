"""
Collision detection module for the tank battle game.

This module implements the collision detection logic for the game.
"""

from typing import Tuple, List
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game entities."""
    
    def __init__(self) -> None:
        """Initialize the collision detector."""
        pass
    
    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """Detect if a collision occurs between the tank and projectile.
        
        Args:
            tank: The tank object to check for collision.
            projectile: The projectile object to check for collision.
            
        Returns:
            True if a collision is detected, False otherwise.
        """
        # Simple distance-based collision detection
        tank_pos = tank.position
        proj_pos = projectile.position
        
        # Calculate squared distance to avoid expensive sqrt operation
        dx = tank_pos[0] - proj_pos[0]
        dy = tank_pos[1] - proj_pos[1]
        distance_squared = dx * dx + dy * dy
        
        # Assume collision radius of 1.0 for both entities
        collision_radius = 1.0
        collision_distance_squared = collision_radius * collision_radius
        
        return distance_squared <= collision_distance_squared