"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles collision detection
between game objects like tanks and projectiles.
"""

from typing import Tuple, List, Optional


class Collision:
    """Handles collision detection between game objects."""
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up internal state for tracking collision information.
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
            True if collision detected, False otherwise
        """
        tank_x, tank_y = tank_position
        proj_x, proj_y = projectile_position
        
        # Calculate Euclidean distance between tank and projectile
        distance_squared = (tank_x - proj_x) ** 2 + (tank_y - proj_y) ** 2
        distance = distance_squared ** 0.5
        
        # Return True if distance is less than or equal to threshold
        return distance <= collision_threshold
    
    def detect_multiple(self, 
                        tank_positions: List[Tuple[float, float]], 
                        projectile_positions: List[Tuple[float, float]],
                        collision_threshold: float = 1.0) -> List[bool]:
        """
        Detect collisions between multiple tanks and projectiles.
        
        Args:
            tank_positions: List of tuples containing (x, y) coordinates of tanks
            projectile_positions: List of tuples containing (x, y) coordinates of projectiles
            collision_threshold: Distance threshold for considering a collision
            
        Returns:
            List of booleans indicating whether each tank-projectile pair collided
        """
        results = []
        
        # Compare each tank with each projectile
        for tank_pos in tank_positions:
            for proj_pos in projectile_positions:
                collision = self.detect(tank_pos, proj_pos, collision_threshold)
                results.append(collision)
                
        return results