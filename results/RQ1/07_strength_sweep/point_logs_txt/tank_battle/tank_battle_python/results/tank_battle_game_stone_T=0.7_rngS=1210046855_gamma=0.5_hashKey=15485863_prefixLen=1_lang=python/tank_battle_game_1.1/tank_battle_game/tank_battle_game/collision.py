"""
Collision detection module for the tank battle game.

This module implements the collision detection logic between game objects.
"""

from typing import Tuple
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game objects."""
    
    def __init__(self, tolerance: float = 0.5) -> None:
        """
        Initialize the collision detector.
        
        Args:
            tolerance: Distance tolerance for collision detection
        """
        self._tolerance = tolerance
    
    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """
        Detect collision between tank and projectile.
        
        Args:
            tank: The tank object
            projectile: The projectile object
            
        Returns:
            bool: True if collision is detected, False otherwise
        """
        tank_pos = tank.position
        proj_pos = projectile.position
        
        # Calculate Euclidean distance between tank and projectile
        dx = tank_pos[0] - proj_pos[0]
        dy = tank_pos[1] - proj_pos[1]
        distance_squared = dx * dx + dy * dy
        
        # Compare with squared tolerance to avoid expensive sqrt operation
        tolerance_squared = self._tolerance * self._tolerance
        
        return distance_squared <= tolerance_squared