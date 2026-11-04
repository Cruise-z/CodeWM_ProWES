"""
Collision detection module for the tank battle game.

This module implements the collision detection logic between game objects.
"""

from typing import Tuple, List


class Collision:
    """Handles collision detection between game objects."""
    
    def detect(self, tank_position: Tuple[float, float], 
               projectile_position: Tuple[float, float],
               obstacle_positions: List[Tuple[float, float]] = None) -> bool:
        """
        Detect collisions between tank, projectile, and obstacles.
        
        Args:
            tank_position: Position of the tank as (x, y) coordinates.
            projectile_position: Position of the projectile as (x, y) coordinates.
            obstacle_positions: List of obstacle positions as (x, y) coordinates.
            
        Returns:
            bool: True if a collision is detected, False otherwise.
        """
        # Initialize obstacle positions if not provided
        if obstacle_positions is None:
            obstacle_positions = []
        
        # Check collision between tank and projectile (simplified)
        # In a real implementation, this would use proper distance calculations
        tank_proj_distance = self._calculate_distance(tank_position, projectile_position)
        if tank_proj_distance < 1.0:  # Threshold for collision
            return True
        
        # Check collision between projectile and obstacles
        for obstacle_pos in obstacle_positions:
            proj_obstacle_distance = self._calculate_distance(projectile_position, obstacle_pos)
            if proj_obstacle_distance < 0.5:  # Threshold for collision
                return True
        
        return False
    
    def _calculate_distance(self, pos1: Tuple[float, float], pos2: Tuple[float, float]) -> float:
        """
        Calculate Euclidean distance between two points.
        
        Args:
            pos1: First point as (x, y) coordinates.
            pos2: Second point as (x, y) coordinates.
            
        Returns:
            float: Euclidean distance between the two points.
        """
        return ((pos1[0] - pos2[0]) ** 2 + (pos1[1] - pos2[1]) ** 2) ** 0.5