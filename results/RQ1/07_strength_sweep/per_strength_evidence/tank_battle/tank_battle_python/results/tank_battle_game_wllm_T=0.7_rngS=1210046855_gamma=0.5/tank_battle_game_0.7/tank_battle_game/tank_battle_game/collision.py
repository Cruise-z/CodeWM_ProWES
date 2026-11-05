"""
Collision detection module for the tank battle game.

This module implements the collision detection logic between game entities.
"""

from typing import Tuple, List


class Collision:
    """Handles collision detection between game entities."""

    def detect(self, tank_position: Tuple[float, float], 
               projectile_position: Tuple[float, float],
               obstacles: List[Tuple[float, float]] = None) -> bool:
        """
        Detect if there is a collision between tank and projectile or obstacles.
        
        Args:
            tank_position: Position of the tank as (x, y) tuple.
            projectile_position: Position of the projectile as (x, y) tuple.
            obstacles: List of obstacle positions as (x, y) tuples.
            
        Returns:
            bool: True if collision detected, False otherwise.
        """
        # Initialize obstacles if not provided
        if obstacles is None:
            obstacles = []
        
        # Check collision between tank and projectile
        tank_x, tank_y = tank_position
        proj_x, proj_y = projectile_position
        
        # Simple distance-based collision detection
        distance = ((tank_x - proj_x) ** 2 + (tank_y - proj_y) ** 2) ** 0.5
        
        # If distance is less than threshold, consider it a collision
        if distance < 1.0:
            return True
            
        # Check collision with obstacles
        for obstacle in obstacles:
            obs_x, obs_y = obstacle
            distance_to_obstacle = ((proj_x - obs_x) ** 2 + (proj_y - obs_y) ** 2) ** 0.5
            
            # If projectile hits an obstacle
            if distance_to_obstacle < 0.5:
                return True
                
        return False