"""
Collision detection module for the tank battle game.

This module implements the collision detection logic for game entities.
"""

from typing import Tuple, List, Any
import math


class Collision:
    """
    Collision detection class for the tank battle game.
    
    This class provides methods to detect collisions between game entities
    and handle collision responses.
    """

    def __init__(self) -> None:
        """Initialize the collision detector."""
        pass

    def detect(self, tank_position: Tuple[float, float], 
               projectile_position: Tuple[float, float],
               projectile_active: bool,
               tank_radius: float = 20.0,
               projectile_radius: float = 5.0) -> bool:
        """
        Detect collision between tank and projectile.
        
        Args:
            tank_position: Position of the tank (x, y)
            projectile_position: Position of the projectile (x, y)
            projectile_active: Whether the projectile is active
            tank_radius: Radius of the tank for collision detection
            projectile_radius: Radius of the projectile for collision detection
            
        Returns:
            True if collision detected, False otherwise
        """
        # No collision possible if projectile is not active
        if not projectile_active:
            return False
            
        # Calculate distance between tank and projectile
        tank_x, tank_y = tank_position
        proj_x, proj_y = projectile_position
        
        # Use Euclidean distance for collision detection
        distance_squared = (tank_x - proj_x) ** 2 + (tank_y - proj_y) ** 2
        collision_distance_squared = (tank_radius + projectile_radius) ** 2
        
        # Return whether distance is less than or equal to collision distance
        return distance_squared <= collision_distance_squared

    def detect_multiple(self, tank_position: Tuple[float, float],
                       projectiles_positions: List[Tuple[float, float]],
                       projectiles_active: List[bool]) -> List[bool]:
        """
        Detect collisions between tank and multiple projectiles.
        
        Args:
            tank_position: Position of the tank (x, y)
            projectiles_positions: List of projectile positions
            projectiles_active: List of projectile activity states
            
        Returns:
            List of boolean values indicating collision for each projectile
        """
        collisions = []
        for proj_pos, proj_active in zip(projectiles_positions, projectiles_active):
            collision = self.detect(tank_position, proj_pos, proj_active)
            collisions.append(collision)
        return collisions