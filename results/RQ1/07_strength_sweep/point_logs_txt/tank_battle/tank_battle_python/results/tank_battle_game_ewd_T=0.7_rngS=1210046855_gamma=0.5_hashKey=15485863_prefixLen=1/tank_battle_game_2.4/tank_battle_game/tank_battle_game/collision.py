"""
Collision detection module for the tank battle game.

This module implements the collision checking logic
as part of the game's pure rules.
"""

from typing import Tuple, List


class Collision:
    """Handles collision detection between game objects."""
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up default parameters for collision detection.
        """
        pass
    
    def detect(self, tank_position: Tuple[float, float], 
               projectile_position: Tuple[float, float],
               tank_size: Tuple[float, float] = (1.0, 1.0),
               projectile_size: Tuple[float, float] = (0.1, 0.1)) -> bool:
        """
        Detect if a collision occurs between tank and projectile.
        
        Args:
            tank_position: Position of the tank (x, y)
            projectile_position: Position of the projectile (x, y)
            tank_size: Size of the tank (width, height)
            projectile_size: Size of the projectile (width, height)
            
        Returns:
            True if collision detected, False otherwise
        """
        tank_x, tank_y = tank_position
        proj_x, proj_y = projectile_position
        tank_width, tank_height = tank_size
        proj_width, proj_height = projectile_size
        
        # Simple axis-aligned bounding box collision detection
        return (abs(tank_x - proj_x) * 2 < (tank_width + proj_width) and
                abs(tank_y - proj_y) * 2 < (tank_height + proj_height))
    
    def detect_multiple(self, 
                       tank_positions: List[Tuple[float, float]],
                       projectile_positions: List[Tuple[float, float]]) -> List[bool]:
        """
        Detect collisions between multiple tanks and projectiles.
        
        Args:
            tank_positions: List of tank positions [(x, y), ...]
            projectile_positions: List of projectile positions [(x, y), ...]
            
        Returns:
            List of boolean values indicating collision status for each pair
        """
        collisions = []
        for tank_pos in tank_positions:
            for proj_pos in projectile_positions:
                collision = self.detect(tank_pos, proj_pos)
                collisions.append(collision)
        return collisions