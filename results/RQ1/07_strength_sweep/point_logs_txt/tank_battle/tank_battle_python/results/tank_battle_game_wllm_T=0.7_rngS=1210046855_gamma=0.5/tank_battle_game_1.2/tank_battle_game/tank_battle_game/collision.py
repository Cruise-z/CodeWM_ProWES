"""
Collision detection module for the tank battle game.

This module implements the collision detection logic between game entities.
"""

from typing import Tuple, List
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game entities."""

    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up default parameters for collision detection.
        """
        self._collision_threshold = 1.0  # Distance threshold for collision

    def detect(self, tank: Tank, projectiles: List[Projectile]) -> bool:
        """
        Detect collisions between tank and projectiles.
        
        Args:
            tank: The tank object to check for collisions.
            projectiles: List of projectile objects to check for collisions.
            
        Returns:
            True if a collision is detected, False otherwise.
        """
        tank_position = tank.position
        
        for projectile in projectiles:
            projectile_position = projectile.position
            
            # Calculate distance between tank and projectile
            distance = self._calculate_distance(tank_position, projectile_position)
            
            # Check if distance is less than collision threshold
            if distance < self._collision_threshold:
                return True
                
        return False

    def _calculate_distance(self, pos1: Tuple[float, float], pos2: Tuple[float, float]) -> float:
        """
        Calculate Euclidean distance between two points.
        
        Args:
            pos1: First point as (x, y) tuple.
            pos2: Second point as (x, y) tuple.
            
        Returns:
            Euclidean distance between the two points.
        """
        return ((pos1[0] - pos2[0]) ** 2 + (pos1[1] - pos2[1]) ** 2) ** 0.5