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
        
        Sets up any necessary internal state for collision detection.
        """
        pass
    
    def detect(self, tank_position: Tuple[float, float], 
               projectile_position: Tuple[float, float],
               tank_size: Tuple[float, float] = (1.0, 1.0),
               projectile_size: Tuple[float, float] = (0.5, 0.5)) -> bool:
        """
        Detect if a collision occurs between tank and projectile.
        
        Args:
            tank_position: Tuple of (x, y) coordinates of the tank
            projectile_position: Tuple of (x, y) coordinates of the projectile
            tank_size: Tuple of (width, height) of the tank
            projectile_size: Tuple of (width, height) of the projectile
            
        Returns:
            True if collision detected, False otherwise
        """
        tank_x, tank_y = tank_position
        proj_x, proj_y = projectile_position
        tank_width, tank_height = tank_size
        proj_width, proj_height = projectile_size
        
        # Simple axis-aligned bounding box collision detection
        # Check if rectangles overlap
        return (abs(tank_x - proj_x) * 2 < (tank_width + proj_width)) and \
               (abs(tank_y - proj_y) * 2 < (tank_height + proj_height))
    
    def detect_multiple(self, 
                       tank_positions: List[Tuple[float, float]], 
                       projectile_positions: List[Tuple[float, float]],
                       tank_sizes: List[Tuple[float, float]] = None,
                       projectile_sizes: List[Tuple[float, float]] = None) -> List[bool]:
        """
        Detect collisions between multiple tanks and projectiles.
        
        Args:
            tank_positions: List of tuples of (x, y) coordinates of tanks
            projectile_positions: List of tuples of (x, y) coordinates of projectiles
            tank_sizes: List of tuples of (width, height) of tanks
            projectile_sizes: List of tuples of (width, height) of projectiles
            
        Returns:
            List of boolean values indicating collision status for each pair
        """
        if tank_sizes is None:
            tank_sizes = [(1.0, 1.0)] * len(tank_positions)
        if projectile_sizes is None:
            projectile_sizes = [(0.5, 0.5)] * len(projectile_positions)
            
        results = []
        for i, tank_pos in enumerate(tank_positions):
            for j, proj_pos in enumerate(projectile_positions):
                collision = self.detect(
                    tank_pos, 
                    proj_pos,
                    tank_sizes[i] if i < len(tank_sizes) else (1.0, 1.0),
                    projectile_sizes[j] if j < len(projectile_sizes) else (0.5, 0.5)
                )
                results.append(collision)
                
        return results