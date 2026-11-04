"""
Collision detection module for the tank battle game.

This module implements the collision checking logic between game entities.
"""

from typing import Tuple, List
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game entities."""
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up the collision detection system with default parameters.
        """
        self._collision_threshold = 1.0  # Default distance threshold for collisions
    
    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """
        Detect if a collision occurs between a tank and a projectile.
        
        Args:
            tank: The tank entity to check for collision.
            projectile: The projectile entity to check for collision.
            
        Returns:
            bool: True if a collision is detected, False otherwise.
        """
        # Get positions of tank and projectile
        tank_x, tank_y = tank._position
        proj_x, proj_y = projectile._position
        
        # Calculate Euclidean distance between tank and projectile
        distance_squared = (tank_x - proj_x) ** 2 + (tank_y - proj_y) ** 2
        
        # Compare with squared threshold to avoid expensive sqrt calculation
        return distance_squared <= self._collision_threshold ** 2
    
    def detect_multiple(self, tanks: List[Tank], projectiles: List[Projectile]) -> List[Tuple[int, int]]:
        """
        Detect all collisions between multiple tanks and projectiles.
        
        Args:
            tanks: List of tank entities to check for collisions.
            projectiles: List of projectile entities to check for collisions.
            
        Returns:
            List of tuples containing indices of colliding tank-projectile pairs.
        """
        collisions = []
        
        # Check each tank against each projectile
        for i, tank in enumerate(tanks):
            for j, projectile in enumerate(projectiles):
                if self.detect(tank, projectile):
                    collisions.append((i, j))
        
        return collisions