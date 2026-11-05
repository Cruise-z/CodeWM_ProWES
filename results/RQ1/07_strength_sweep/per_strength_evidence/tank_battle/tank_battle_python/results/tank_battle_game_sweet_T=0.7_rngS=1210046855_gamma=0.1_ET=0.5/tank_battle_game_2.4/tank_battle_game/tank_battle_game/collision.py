"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles collision detection
between game entities like tanks and projectiles.
"""

from typing import Tuple, List, Optional


class Collision:
    """Handles collision detection between game entities."""
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up internal state for tracking collisions.
        """
        pass
    
    def detect(self, tank_position: Tuple[float, float], 
               projectile_positions: List[Tuple[float, float]], 
               collision_radius: float = 1.0) -> Optional[Tuple[int, int]]:
        """
        Detect collisions between tank and projectiles.
        
        Args:
            tank_position: Tuple of (x, y) coordinates of the tank
            projectile_positions: List of tuples containing (x, y) coordinates of projectiles
            collision_radius: Radius within which collisions are detected
            
        Returns:
            Tuple of (tank_index, projectile_index) if collision detected, otherwise None
        """
        tank_x, tank_y = tank_position
        
        for i, proj_pos in enumerate(projectile_positions):
            proj_x, proj_y = proj_pos
            
            # Calculate distance between tank and projectile
            distance_squared = (tank_x - proj_x) ** 2 + (tank_y - proj_y) ** 2
            
            # Check if distance is less than collision radius
            if distance_squared <= collision_radius ** 2:
                return (0, i)  # Assuming tank index is 0
                
        return None