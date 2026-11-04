"""
Collision detection module for the tank battle game.

This module implements the collision detection logic between game entities.
"""

from typing import Tuple, List
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """
    Handles collision detection between game entities.
    
    This class provides methods to detect when different game objects
    intersect or come into contact with each other.
    """
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up the collision detection system with default parameters.
        """
        self._collision_threshold = 1.0  # Default distance threshold for collision
    
    def detect(self, tank: Tank, projectiles: List[Projectile]) -> bool:
        """
        Detect collisions between the tank and projectiles.
        
        Args:
            tank: The tank object to check for collisions.
            projectiles: A list of projectile objects to check for collisions.
            
        Returns:
            bool: True if a collision is detected, False otherwise.
        """
        # Get tank position
        tank_position = tank._position
        
        # Check each projectile for collision with tank
        for projectile in projectiles:
            projectile_position = projectile._position
            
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
            float: The Euclidean distance between the two points.
        """
        x1, y1 = pos1
        x2, y2 = pos2
        return ((x2 - x1) ** 2 + (y2 - y1) ** 2) ** 0.5