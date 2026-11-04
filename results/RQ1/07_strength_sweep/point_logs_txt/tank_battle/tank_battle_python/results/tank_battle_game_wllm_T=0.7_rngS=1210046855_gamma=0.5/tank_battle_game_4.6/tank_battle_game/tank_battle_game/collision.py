"""
Collision detection module for the tank battle game.

This module implements collision detection logic between game entities.
"""

from typing import Tuple, Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game entities."""
    
    def __init__(self) -> None:
        """Initialize the collision detector."""
        pass
    
    def detect_tank_projectile_collision(self, tank: Tank, projectile: Projectile) -> bool:
        """Detect if a projectile collides with a tank.
        
        Args:
            tank (Tank): The tank to check collision with.
            projectile (Projectile): The projectile to check collision with.
            
        Returns:
            bool: True if collision occurred, False otherwise.
        """
        if not projectile.is_active() or tank.is_destroyed():
            return False
            
        # Simple distance-based hit detection
        tank_pos = tank.get_position()
        proj_pos = projectile.get_position()
        
        distance_squared = (
            (proj_pos[0] - tank_pos[0]) ** 2 +
            (proj_pos[1] - tank_pos[1]) ** 2
        )
        
        # Assume a hit radius of 10 units
        hit_radius_squared = 100.0
        
        return distance_squared <= hit_radius_squared
    
    def detect_projectile_wall_collision(self, projectile: Projectile, 
                                       wall_bounds: Tuple[float, float, float, float]) -> bool:
        """Detect if a projectile collides with game boundaries/walls.
        
        Args:
            projectile (Projectile): The projectile to check collision with walls.
            wall_bounds (Tuple[float, float, float, float]): Wall boundaries as (left, right, top, bottom).
            
        Returns:
            bool: True if collision with walls occurred, False otherwise.
        """
        if not projectile.is_active():
            return False
            
        proj_pos = projectile.get_position()
        left, right, top, bottom = wall_bounds
        
        return (proj_pos[0] <= left or proj_pos[0] >= right or 
                proj_pos[1] <= top or proj_pos[1] >= bottom)