"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles collision detection
between game objects like tanks and projectiles.
"""

from typing import Tuple, List
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game objects."""
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up internal state for tracking collision-related data.
        """
        pass
    
    def detect(self, tanks: List[Tank], projectiles: List[Projectile]) -> List[Tuple[int, int]]:
        """
        Detect collisions between tanks and projectiles.
        
        Args:
            tanks: List of Tank objects to check for collisions
            projectiles: List of Projectile objects to check for collisions
            
        Returns:
            List of tuples representing collided pairs (tank_index, projectile_index)
        """
        collisions = []
        
        # Check each tank against each projectile
        for tank_idx, tank in enumerate(tanks):
            for proj_idx, projectile in enumerate(projectiles):
                if self._is_colliding(tank, projectile):
                    collisions.append((tank_idx, proj_idx))
        
        return collisions
    
    def _is_colliding(self, tank: Tank, projectile: Projectile) -> bool:
        """
        Determine if a tank and projectile are colliding.
        
        Args:
            tank: The tank object to check
            projectile: The projectile object to check
            
        Returns:
            True if the tank and projectile are colliding, False otherwise
        """
        # Simple distance-based collision detection
        tank_x, tank_y = tank._position
        proj_x, proj_y = projectile._position
        
        # Calculate squared distance to avoid sqrt operation
        dx = tank_x - proj_x
        dy = tank_y - proj_y
        distance_squared = dx * dx + dy * dy
        
        # Assume collision if distance is less than a threshold (e.g., 10 units)
        # In a real implementation, this would use actual tank and projectile dimensions
        collision_threshold_squared = 100.0  # 10^2
        
        return distance_squared <= collision_threshold_squared