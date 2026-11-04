"""
Collision detection module for the tank battle game.

This module implements collision detection logic between projectiles and tanks.
"""

from typing import Optional
from tank_battle_game.projectile import Projectile
from tank_battle_game.tank import Tank


class Collision:
    """Handles collision detection between game entities."""
    
    def __init__(self, detection_radius: float = 1.0) -> None:
        """Initialize collision detector with a detection radius.
        
        Args:
            detection_radius: Radius within which collisions are detected
        """
        self._detection_radius: float = detection_radius
        
    def detect(self, projectile: Projectile, tank: Tank) -> bool:
        """Detect if a projectile collides with a tank.
        
        Args:
            projectile: The projectile to check for collision
            tank: The tank to check for collision
            
        Returns:
            True if collision is detected, False otherwise
        """
        # Get positions of both entities
        proj_x, proj_y = projectile.get_position()
        tank_x, tank_y = tank.get_position()
        
        # Calculate distance between projectile and tank
        dx = proj_x - tank_x
        dy = proj_y - tank_y
        distance_squared = dx * dx + dy * dy
        
        # Compare with squared detection radius to avoid sqrt computation
        return distance_squared <= self._detection_radius * self._detection_radius