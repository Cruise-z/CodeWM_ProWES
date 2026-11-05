"""
Collision detection module for the tank battle game.

This module implements the collision detection logic between game objects.
"""

from typing import Optional
from tank_battle_game.projectile import Projectile
from tank_battle_game.tank import Tank


class Collision:
    """Handles collision detection between game objects."""
    
    def __init__(self) -> None:
        """Initialize the collision detector."""
        pass
    
    def detect(self, projectile: Optional[Projectile], tank: Tank) -> bool:
        """Detect collision between a projectile and a tank.
        
        Args:
            projectile: The projectile to check collision with
            tank: The tank to check collision with
            
        Returns:
            True if collision is detected, False otherwise
        """
        # Check if projectile exists and is active
        if projectile is None or not projectile.is_active():
            return False
            
        # Get positions of both objects
        proj_x, proj_y = projectile.get_position()
        tank_x, tank_y = tank.get_position()
        
        # Calculate squared distance to avoid sqrt computation
        dx = proj_x - tank_x
        dy = proj_y - tank_y
        distance_squared = dx * dx + dy * dy
        
        # Collision occurs if distance is less than threshold
        # Using squared distance to avoid expensive sqrt operation
        collision_threshold_squared = 25.0  # 5 units radius squared
        
        return distance_squared <= collision_threshold_squared