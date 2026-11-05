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
        """
        Detect if there is a collision between tank and projectile or obstacles.
        
        Args:
            tank_position: Position of the tank as (x, y) tuple.
            projectile_position: Position of the projectile as (x, y) tuple.
            obstacles: List of obstacle positions as (x, y) tuples.
            
        Returns:
            bool: True if collision detected, False otherwise.
        """
        # Default obstacles list if none provided
        if obstacles is None:
            obstacles = []
            
        # Check collision between tank and projectile
        tank_x, tank_y = tank_position
        proj_x, proj_y = projectile_position
        
        # Simple distance-based collision detection
        distance_squared = (tank_x - proj_x) ** 2 + (tank_y - proj_y) ** 2
        collision_distance = 1.0  # Arbitrary threshold for collision
        
        if distance_squared <= collision_distance ** 2:
            return True
            
        # Check collision with obstacles
        for obstacle in obstacles:
            obs_x, obs_y = obstacle
            distance_squared = (proj_x - obs_x) ** 2 + (proj_y - obs_y) ** 2
            
            if distance_squared <= collision_distance ** 2:
                return True
                
        return False