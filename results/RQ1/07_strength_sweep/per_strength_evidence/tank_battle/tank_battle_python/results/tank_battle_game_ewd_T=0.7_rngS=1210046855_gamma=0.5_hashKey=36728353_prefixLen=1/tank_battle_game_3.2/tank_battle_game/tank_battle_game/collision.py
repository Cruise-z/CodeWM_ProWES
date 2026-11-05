"""
Collision detection module for the tank battle game.

This module implements the collision checking logic between game entities.
"""

from typing import Tuple, Optional


class Collision:
    """Handles collision detection between game entities."""
    
    def detect(self, tank_pos: Tuple[float, float], 
               projectile_pos: Tuple[float, float], 
               collision_distance: float = 1.0) -> Optional[bool]:
        """Detect if a collision occurs between tank and projectile.
        
        Args:
            tank_pos: The (x, y) position of the tank.
            projectile_pos: The (x, y) position of the projectile.
            collision_distance: The minimum distance for a collision to occur.
            
        Returns:
            True if a collision is detected, False if no collision,
            None if either position is invalid.
        """
        # Validate input positions
        if not isinstance(tank_pos, tuple) or len(tank_pos) != 2:
            return None
        if not isinstance(projectile_pos, tuple) or len(projectile_pos) != 2:
            return None
            
        tank_x, tank_y = tank_pos
        proj_x, proj_y = projectile_pos
        
        # Calculate Euclidean distance between tank and projectile
        dx = tank_x - proj_x
        dy = tank_y - proj_y
        distance_squared = dx * dx + dy * dy
        
        # Compare with collision distance squared to avoid sqrt calculation
        collision_distance_squared = collision_distance * collision_distance
        
        # Return True if collision occurred, False otherwise
        return distance_squared <= collision_distance_squared