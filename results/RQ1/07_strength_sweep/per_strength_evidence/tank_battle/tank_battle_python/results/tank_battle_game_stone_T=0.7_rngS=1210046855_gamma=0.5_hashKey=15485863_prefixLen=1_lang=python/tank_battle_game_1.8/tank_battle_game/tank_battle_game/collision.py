"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles collision detection
between game objects such as tanks and projectiles.
"""

from typing import Tuple, List, Optional


class Collision:
    """Handles collision detection logic for the tank battle game."""
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up any necessary data structures for tracking collisions.
        """
        pass
    
    def detect(self, tank_position: Tuple[float, float], 
               projectile_position: Tuple[float, float],
               collision_radius: float = 1.0) -> bool:
        """
        Detect if a collision occurs between tank and projectile.
        
        Args:
            tank_position: Tuple of (x, y) coordinates for the tank
            projectile_position: Tuple of (x, y) coordinates for the projectile
            collision_radius: Radius within which collision is detected
            
        Returns:
            True if collision detected, False otherwise
        """
        tank_x, tank_y = tank_position
        proj_x, proj_y = projectile_position
        
        # Calculate Euclidean distance between tank and projectile
        distance_squared = (tank_x - proj_x) ** 2 + (tank_y - proj_y) ** 2
        
        # Compare with squared collision radius to avoid sqrt calculation
        return distance_squared <= collision_radius ** 2
    
    def detect_multiple(self, 
                       tank_positions: List[Tuple[float, float]], 
                       projectile_positions: List[Tuple[float, float]],
                       collision_radius: float = 1.0) -> List[bool]:
        """
        Detect collisions between multiple tanks and projectiles.
        
        Args:
            tank_positions: List of tuples containing (x, y) coordinates for tanks
            projectile_positions: List of tuples containing (x, y) coordinates for projectiles
            collision_radius: Radius within which collision is detected
            
        Returns:
            List of boolean values indicating whether each tank-projectile pair collided
        """
        results = []
        for tank_pos in tank_positions:
            for proj_pos in projectile_positions:
                results.append(self.detect(tank_pos, proj_pos, collision_radius))
        return results