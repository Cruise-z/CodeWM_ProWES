"""
Collision detection module for the tank battle game.

This module implements the collision detection logic between game objects
such as tanks and projectiles.
"""

from typing import Tuple, List, Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """
    Collision detection class for the tank battle game.
    
    This class provides methods to detect collisions between different game objects
    and handle the appropriate responses.
    """

    def __init__(self) -> None:
        """Initialize the collision detector with default settings."""
        self._collision_threshold = 20.0  # Distance threshold for collision detection

    def detect(self, tank: Tank, projectiles: List[Projectile]) -> Optional[Tuple[int, int]]:
        """
        Detect collisions between the tank and projectiles.
        
        Args:
            tank: The tank object to check for collisions
            projectiles: List of projectile objects to check for collisions
            
        Returns:
            Tuple of (tank_index, projectile_index) if collision detected, None otherwise
        """
        tank_pos = tank.get_position()
        
        for i, projectile in enumerate(projectiles):
            if not projectile.is_active():
                continue
                
            proj_pos = projectile.get_position()
            distance = self._calculate_distance(tank_pos, proj_pos)
            
            if distance < self._collision_threshold:
                return (0, i)  # Assuming tank index is 0, projectile index is i
                
        return None

    def _calculate_distance(self, pos1: Tuple[float, float], pos2: Tuple[float, float]) -> float:
        """
        Calculate Euclidean distance between two points.
        
        Args:
            pos1: First point as (x, y)
            pos2: Second point as (x, y)
            
        Returns:
            Euclidean distance between the two points
        """
        x1, y1 = pos1
        x2, y2 = pos2
        return ((x2 - x1) ** 2 + (y2 - y1) ** 2) ** 0.5