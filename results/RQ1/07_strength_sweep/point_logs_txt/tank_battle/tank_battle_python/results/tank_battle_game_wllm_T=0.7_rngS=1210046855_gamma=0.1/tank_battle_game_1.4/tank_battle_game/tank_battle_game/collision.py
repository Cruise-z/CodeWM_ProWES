"""
Collision detection module for the tank battle game.

This module implements the collision detection logic between game entities.
"""

from typing import Tuple, Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """
    Collision detection class for the tank battle game.
    
    This class provides methods to detect collisions between different game entities.
    """

    def __init__(self, collision_threshold: float = 100.0) -> None:
        """
        Initialize the collision detector with a threshold.
        
        Args:
            collision_threshold: Squared distance threshold for collision detection
        """
        self._collision_threshold = collision_threshold

    def detect(
        self, 
        tank: Tank, 
        projectile: Projectile
    ) -> Optional[Tuple[float, float]]:
        """
        Detect collision between a tank and a projectile.
        
        Args:
            tank: Tank instance to check collision with
            projectile: Projectile instance to check collision with
            
        Returns:
            Position tuple (x, y) of the collision point if detected, otherwise None
        """
        if not projectile.get_active():
            return None
            
        tank_pos = tank.get_position()
        proj_pos = projectile.get_position()
        
        # Calculate distance squared between projectile and tank
        dx = proj_pos[0] - tank_pos[0]
        dy = proj_pos[1] - tank_pos[1]
        distance_squared = dx * dx + dy * dy
        
        # If close enough, return collision point
        if distance_squared < self._collision_threshold:
            return proj_pos
            
        return None