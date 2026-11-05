"""
Collision detection module for the tank battle game.

This module implements the collision detection logic for the tank battle game,
handling detection between various game entities.
"""

from typing import Tuple, List, Optional


class Collision:
    """Handles collision detection between game entities."""

    def detect(self, tank_position: Tuple[float, float], 
               projectile_position: Tuple[float, float],
               obstacle_positions: Optional[List[Tuple[float, float]]] = None) -> bool:
        """
        Detect collisions between tank, projectile, and obstacles.
        
        Args:
            tank_position: Current position of the tank as (x, y)
            projectile_position: Current position of the projectile as (x, y)
            obstacle_positions: List of obstacle positions as [(x, y), ...], 
                               defaults to empty list if None
            
        Returns:
            bool: True if a collision is detected, False otherwise
        """
        # Initialize obstacle positions if not provided
        if obstacle_positions is None:
            obstacle_positions = []
            
        # Check collision between projectile and tank (simplified)
        # In a real implementation, this would check distance between points
        proj_x, proj_y = projectile_position
        tank_x, tank_y = tank_position
        
        # Simple distance-based collision detection
        distance = ((proj_x - tank_x) ** 2 + (proj_y - tank_y) ** 2) ** 0.5
        
        # If distance is less than a threshold, consider it a hit
        if distance < 1.0:
            return True
            
        # Check collision with obstacles
        for obs_pos in obstacle_positions:
            obs_x, obs_y = obs_pos
            distance = ((proj_x - obs_x) ** 2 + (proj_y - obs_y) ** 2) ** 0.5
            
            # If distance is less than a threshold, consider it a hit
            if distance < 0.5:
                return True
                
        return False