"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles collision
detection logic between game entities.
"""

from typing import Tuple, List
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game entities."""
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up any necessary internal state for collision detection.
        """
        pass
    
    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """
        Detect collision between tank and projectile.
        
        Args:
            tank: The tank object to check collision with
            projectile: The projectile object to check collision with
            
        Returns:
            True if collision is detected, False otherwise
        """
        # Simple distance-based collision detection
        tank_pos = tank.position
        proj_pos = projectile.position
        
        # Calculate squared distance to avoid sqrt computation
        dx = tank_pos[0] - proj_pos[0]
        dy = tank_pos[1] - proj_pos[1]
        distance_squared = dx * dx + dy * dy
        
        # Assume collision radius of 10 units for simplicity
        collision_radius = 10.0
        collision_radius_squared = collision_radius * collision_radius
        
        return distance_squared <= collision_radius_squared