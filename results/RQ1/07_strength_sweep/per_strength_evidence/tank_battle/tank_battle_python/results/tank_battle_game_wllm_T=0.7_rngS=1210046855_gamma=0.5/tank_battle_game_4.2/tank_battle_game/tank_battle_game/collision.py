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
        """Detect collision between a tank and a projectile.
        
        Args:
            tank (Tank): The tank to check collision with.
            projectile (Projectile): The projectile to check collision with.
            
        Returns:
            bool: True if collision occurred, False otherwise.
        """
        if not projectile.get_active() or tank.is_destroyed():
            return False
            
        # Simple distance-based collision check
        tank_pos = tank.get_position()
        proj_pos = projectile.get_position()
        
        # Calculate squared distance to avoid expensive sqrt operation
        distance_squared = (
            (proj_pos[0] - tank_pos[0]) ** 2 +
            (proj_pos[1] - tank_pos[1]) ** 2
        )
        
        # Assume collision radius of 10 units for simplicity
        return distance_squared < 100  # 10^2