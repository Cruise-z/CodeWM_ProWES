"""
Collision detection module for the tank battle game.

This module implements the collision checking logic between game objects,
which is a pure rule implementation in the game domain.
"""

from typing import Tuple, List
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """
    Collision detection system for the tank battle game.
    
    This class provides methods to detect collisions between game objects
    such as tanks and projectiles, implementing the core collision rules
    of the game.
    """
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up the collision system with default parameters.
        """
        self._collision_threshold: float = 1.0  # Distance threshold for collision
    
    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """
        Detect collision between a tank and a projectile.
        
        Checks if the projectile is close enough to the tank to be considered
        a collision, based on the configured collision threshold.
        
        Args:
            tank: The tank object to check collision against
            projectile: The projectile object to check collision with
            
        Returns:
            bool: True if collision is detected, False otherwise
        """
        tank_pos = tank.get_position()
        proj_pos = projectile.get_position()
        
        # Calculate Euclidean distance between tank and projectile
        distance = self._calculate_distance(tank_pos, proj_pos)
        
        # Return True if distance is less than or equal to threshold
        return distance <= self._collision_threshold
    
    def _calculate_distance(self, pos1: Tuple[float, float], pos2: Tuple[float, float]) -> float:
        """
        Calculate Euclidean distance between two points.
        
        Args:
            pos1: First point as (x, y) tuple
            pos2: Second point as (x, y) tuple
            
        Returns:
            float: The Euclidean distance between the two points
        """
        x1, y1 = pos1
        x2, y2 = pos2
        return ((x2 - x1) ** 2 + (y2 - y1) ** 2) ** 0.5
    
    def set_collision_threshold(self, threshold: float) -> None:
        """
        Set the collision detection threshold.
        
        Args:
            threshold: New distance threshold for collision detection
        """
        self._collision_threshold = threshold
    
    def get_collision_threshold(self) -> float:
        """
        Get the current collision detection threshold.
        
        Returns:
            float: The current collision threshold
        """
        return self._collision_threshold