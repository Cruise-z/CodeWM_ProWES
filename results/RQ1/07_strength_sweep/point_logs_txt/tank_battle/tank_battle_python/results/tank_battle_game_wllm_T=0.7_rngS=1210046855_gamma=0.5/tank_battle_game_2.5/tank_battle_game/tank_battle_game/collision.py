"""
Collision detection module for the tank battle game.

This module implements the collision detection logic for game entities.
"""

from typing import Tuple, List


class Collision:
    """Handles collision detection between game entities."""
    
    def detect(self, tank_position: Tuple[float, float], 
               projectile_position: Tuple[float, float],
               obstacles: List[Tuple[float, float]] = None) -> bool:
        """Detect if a collision occurs between the tank, projectile, and obstacles.
        
        Args:
            tank_position: The current position of the tank as (x, y) coordinates.
            projectile_position: The current position of the projectile as (x, y) coordinates.
            obstacles: A list of obstacle positions as (x, y) coordinates.
            
        Returns:
            bool: True if a collision is detected, False otherwise.
        """
        # Initialize obstacles list if not provided
        if obstacles is None:
            obstacles = []
        
        # Check if projectile hit tank (simplified distance-based check)
        distance_to_tank = self._calculate_distance(projectile_position, tank_position)
        if distance_to_tank < 1.0:  # Threshold for collision
            return True
        
        # Check if projectile hit any obstacle
        for obstacle in obstacles:
            distance_to_obstacle = self._calculate_distance(projectile_position, obstacle)
            if distance_to_obstacle < 0.5:  # Threshold for obstacle collision
                return True
        
        return False
    
    def _calculate_distance(self, pos1: Tuple[float, float], 
                           pos2: Tuple[float, float]) -> float:
        """Calculate Euclidean distance between two points.
        
        Args:
            pos1: First point as (x, y) coordinates.
            pos2: Second point as (x, y) coordinates.
            
        Returns:
            float: The Euclidean distance between the two points.
        """
        return ((pos1[0] - pos2[0]) ** 2 + (pos1[1] - pos2[1]) ** 2) ** 0.5