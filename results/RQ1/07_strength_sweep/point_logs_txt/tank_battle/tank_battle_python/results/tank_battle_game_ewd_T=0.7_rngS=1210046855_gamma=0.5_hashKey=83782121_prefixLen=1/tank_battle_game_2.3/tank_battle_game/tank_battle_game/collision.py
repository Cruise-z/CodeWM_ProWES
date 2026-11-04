"""
Collision detection module for the tank battle game.

This module implements the collision detection logic between game objects
such as projectiles and tanks.
"""

from typing import Optional
from tank_battle_game.projectile import Projectile
from tank_battle_game.tank import Tank


class Collision:
    """Handles collision detection between game objects."""
    
    def __init__(self) -> None:
        """Initialize the collision detector."""
        pass
    
    def detect(self, projectile: Projectile, tank: Tank) -> bool:
        """Detect if a projectile has collided with a tank.
        
        Args:
            projectile: The projectile to check for collision
            tank: The tank to check for collision
            
        Returns:
            True if collision occurred, False otherwise
        """
        # Check if projectile is active before detecting collision
        if not projectile.is_active():
            return False
            
        # Get positions of both objects
        proj_x, proj_y = projectile.get_position()
        tank_x, tank_y = tank.get_position()
        
        # Calculate squared distance to avoid sqrt operation
        dx = proj_x - tank_x
        dy = proj_y - tank_y
        distance_squared = dx * dx + dy * dy
        
        # Collision occurs if distance is less than threshold
        # Using squared distance to avoid expensive sqrt calculation
        collision_threshold = 25.0  # Same threshold as in projectile.interact
        
        return distance_squared < collision_threshold