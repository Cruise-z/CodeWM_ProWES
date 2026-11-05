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
               collision_radius: float = 1.0) -> bool:
        """
        Detect if a collision occurs between tank and projectile.
        
        Args:
            tank_position: Tuple of (x, y) coordinates of the tank
            projectile_position: Tuple of (x, y) coordinates of the projectile
            collision_radius: Radius within which collision is detected
            
        Returns:
            True if collision occurs, False otherwise
        """
        tank_x, tank_y = tank_position
        proj_x, proj_y = projectile_position
        
        # Calculate Euclidean distance between tank and projectile
        distance_squared = (tank_x - proj_x) ** 2 + (tank_y - proj_y) ** 2
        
        # Compare with squared collision radius to avoid sqrt computation
        return distance_squared <= collision_radius ** 2
    
    def detect_multiple(self, 
                       positions: List[Tuple[float, float]], 
                       target_position: Tuple[float, float],
                       collision_radius: float = 1.0) -> List[bool]:
        """
        Detect collisions between multiple objects and a target.
        
        Args:
            positions: List of (x, y) coordinate tuples to check
            target_position: Target (x, y) coordinate tuple
            collision_radius: Radius within which collision is detected
            
        Returns:
            List of boolean values indicating collision status for each position
        """
        target_x, target_y = target_position
        results = []
        
        for pos_x, pos_y in positions:
            distance_squared = (pos_x - target_x) ** 2 + (pos_y - target_y) ** 2
            results.append(distance_squared <= collision_radius ** 2)
            
        return results