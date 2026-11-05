"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles collision detection
between game entities.
"""

from typing import Tuple, List
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game entities."""
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Creates a collision detector with default settings.
        """
        pass
    
    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """
        Detect collision between tank and projectile.
        
        Args:
            tank: The tank object to check collision with.
            projectile: The projectile object to check collision with.
            
        Returns:
            True if collision is detected, False otherwise.
        """
        # Simple distance-based collision detection
        # Calculate distance between tank and projectile positions
        tank_pos = tank.position
        proj_pos = projectile.position
        
        # Calculate squared distance to avoid sqrt computation
        dx = tank_pos[0] - proj_pos[0]
        dy = tank_pos[1] - proj_pos[1]
        distance_squared = dx * dx + dy * dy
        
        # Define collision threshold (radius sum)
        # For simplicity, assuming both tank and projectile have radius 1.0
        collision_threshold_squared = 4.0  # (1+1)^2
        
        return distance_squared <= collision_threshold_squared