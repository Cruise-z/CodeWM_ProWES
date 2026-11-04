"""
Collision detection module for the tank battle game.

This module implements the collision detection logic between game entities.
"""

from typing import Tuple, List, Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """
    Collision detection class for the tank battle game.
    
    This class handles detecting collisions between different game entities
    such as tanks and projectiles.
    """

    def __init__(self) -> None:
        """Initialize the collision detector."""
        self._collision_threshold = 10.0  # Distance threshold for collision detection
        
    def detect(self, tank: Tank, projectiles: List[Projectile]) -> Optional[Tuple[int, int]]:
        """
        Detect collisions between tank and projectiles.
        
        Args:
            tank: The tank object to check for collisions
            projectiles: List of active projectiles to check against
            
        Returns:
            Tuple of (tank_index, projectile_index) if collision detected, None otherwise
        """
        tank_pos = tank.position
        
        # Check each projectile for collision with tank
        for i, projectile in enumerate(projectiles):
            if not projectile.active:
                continue
                
            proj_pos = projectile.position
            distance = self._calculate_distance(tank_pos, proj_pos)
            
            if distance <= self._collision_threshold:
                return (0, i)  # Assuming tank index is 0, projectile index is i
                
        return None
        
    def _calculate_distance(self, pos1: Tuple[float, float], pos2: Tuple[float, float]) -> float:
        """
        Calculate Euclidean distance between two points.
        
        Args:
            pos1: First point as (x, y)
            pos2: Second point as (x, y)
            
        Returns:
            Distance between the two points
        """
        import math
        dx = pos1[0] - pos2[0]
        dy = pos1[1] - pos2[1]
        return math.sqrt(dx * dx + dy * dy)