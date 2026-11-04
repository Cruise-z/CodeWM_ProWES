"""
Collision detection module for the tank battle game.

This module implements the collision detection logic between game entities.
"""

from typing import Tuple, List
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game entities."""
    
    def __init__(self) -> None:
        """Initialize the collision detector."""
        pass
    
    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """Detect if a collision occurs between the tank and projectile.
        
        Args:
            tank: The tank entity to check for collision.
            projectile: The projectile entity to check for collision.
            
        Returns:
            True if a collision is detected, False otherwise.
        """
        # Simple distance-based collision detection
        tank_pos = tank.position
        proj_pos = projectile.position
        
        # Calculate the distance between tank and projectile
        distance_squared = (tank_pos[0] - proj_pos[0])**2 + (tank_pos[1] - proj_pos[1])**2
        
        # Define collision threshold (radius sum)
        collision_threshold_squared = 1.0  # Adjust as needed
        
        return distance_squared <= collision_threshold_squared
    
    def detect_multiple(self, tanks: List[Tank], projectiles: List[Projectile]) -> List[Tuple[int, int]]:
        """Detect all collisions between multiple tanks and projectiles.
        
        Args:
            tanks: List of tank entities.
            projectiles: List of projectile entities.
            
        Returns:
            List of tuples containing (tank_index, projectile_index) for each collision.
        """
        collisions = []
        
        for i, tank in enumerate(tanks):
            for j, projectile in enumerate(projectiles):
                if self.detect(tank, projectile):
                    collisions.append((i, j))
        
        return collisions