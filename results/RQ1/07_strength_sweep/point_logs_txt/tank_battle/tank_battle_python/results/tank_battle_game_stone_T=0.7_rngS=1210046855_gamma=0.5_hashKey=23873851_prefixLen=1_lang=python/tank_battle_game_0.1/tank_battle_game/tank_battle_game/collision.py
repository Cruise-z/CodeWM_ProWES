"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles collision detection
logic between different game objects.
"""

from typing import Tuple, List


class Collision:
    """Handles collision detection between game objects."""
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up default parameters for collision detection.
        """
        self.collision_threshold: float = 10.0  # Distance threshold for collision
    
    def detect(self, tank_position: Tuple[float, float], 
               projectile_position: Tuple[float, float]) -> bool:
        """
        Detect collision between tank and projectile.
        
        Args:
            tank_position: Tuple of (x, y) coordinates for the tank
            projectile_position: Tuple of (x, y) coordinates for the projectile
            
        Returns:
            bool: True if collision detected, False otherwise
        """
        tank_x, tank_y = tank_position
        proj_x, proj_y = projectile_position
        
        # Calculate Euclidean distance between tank and projectile
        distance_squared = (tank_x - proj_x) ** 2 + (tank_y - proj_y) ** 2
        distance = distance_squared ** 0.5
        
        # Return true if distance is less than collision threshold
        return distance < self.collision_threshold
    
    def detect_walls(self, position: Tuple[float, float], 
                     boundaries: Tuple[float, float, float, float]) -> bool:
        """
        Detect collision with game boundaries/walls.
        
        Args:
            position: Tuple of (x, y) coordinates to check
            boundaries: Tuple of (left, right, top, bottom) boundaries
            
        Returns:
            bool: True if collision with wall detected, False otherwise
        """
        x, y = position
        left, right, top, bottom = boundaries
        
        # Check if position is outside boundaries
        return (x <= left or x >= right or y <= top or y >= bottom)
    
    def detect_obstacles(self, position: Tuple[float, float], 
                        obstacles: List[Tuple[float, float]]) -> bool:
        """
        Detect collision with obstacles.
        
        Args:
            position: Tuple of (x, y) coordinates to check
            obstacles: List of obstacle positions as (x, y) tuples
            
        Returns:
            bool: True if collision with any obstacle detected, False otherwise
        """
        x, y = position
        
        # Check each obstacle
        for obstacle_x, obstacle_y in obstacles:
            # Simple distance-based collision check
            distance_squared = (x - obstacle_x) ** 2 + (y - obstacle_y) ** 2
            distance = distance_squared ** 0.5
            
            if distance < self.collision_threshold:
                return True
                
        return False