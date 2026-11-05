"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles collision detection
logic between game objects.
"""

from typing import Tuple, List, Optional


class Collision:
    """Handles collision detection between game objects."""
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up internal state for tracking collision-related information.
        """
        pass
    
    def detect(self, 
               tank_position: Tuple[float, float], 
               projectile_position: Tuple[float, float],
               collision_threshold: float = 1.0) -> bool:
        """
        Detect if a collision occurs between tank and projectile.
        
        Args:
            tank_position: Tuple of (x, y) coordinates of the tank
            projectile_position: Tuple of (x, y) coordinates of the projectile
            collision_threshold: Distance threshold for considering a collision
            
        Returns:
            True if collision is detected, False otherwise
        """
        tank_x, tank_y = tank_position
        proj_x, proj_y = projectile_position
        
        # Calculate Euclidean distance between tank and projectile
        distance_squared = (tank_x - proj_x) ** 2 + (tank_y - proj_y) ** 2
        
        # Compare with threshold squared to avoid expensive sqrt operation
        return distance_squared <= collision_threshold ** 2
    
    def detect_multiple(self,
                        positions: List[Tuple[float, float]],
                        target_position: Tuple[float, float],
                        collision_threshold: float = 1.0) -> List[int]:
        """
        Detect collisions between multiple objects and a target.
        
        Args:
            positions: List of (x, y) tuples representing object positions
            target_position: Target (x, y) tuple to check against
            collision_threshold: Distance threshold for considering a collision
            
        Returns:
            List of indices of collided objects
        """
        collided_indices = []
        target_x, target_y = target_position
        
        for i, (obj_x, obj_y) in enumerate(positions):
            distance_squared = (obj_x - target_x) ** 2 + (obj_y - target_y) ** 2
            if distance_squared <= collision_threshold ** 2:
                collided_indices.append(i)
                
        return collided_indices