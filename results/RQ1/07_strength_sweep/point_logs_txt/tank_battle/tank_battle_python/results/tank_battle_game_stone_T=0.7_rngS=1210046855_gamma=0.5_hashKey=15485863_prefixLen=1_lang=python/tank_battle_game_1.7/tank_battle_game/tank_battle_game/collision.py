"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles collision detection
between game objects such as tanks and projectiles.
"""

from typing import Tuple, List, Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game objects."""
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up any necessary data structures for tracking collisions.
        """
        pass
    
    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """
        Detect collision between tank and projectile.
        
        Args:
            tank: The tank object to check collision with
            projectile: The projectile object to check collision with
            
        Returns:
            True if collision is detected, False otherwise
        """
        # Simple distance-based collision detection
        # In a real game, this would be more sophisticated
        distance_squared = (tank.x - projectile.x) ** 2 + (tank.y - projectile.y) ** 2
        # Using a simple threshold for collision detection
        collision_threshold = 0.5
        return distance_squared < collision_threshold ** 2
    
    def detect_multiple(self, tanks: List[Tank], projectiles: List[Projectile]) -> List[Tuple[int, int]]:
        """
        Detect all collisions between multiple tanks and projectiles.
        
        Args:
            tanks: List of tank objects
            projectiles: List of projectile objects
            
        Returns:
            List of tuples containing indices of colliding tank and projectile
        """
        collisions = []
        for i, tank in enumerate(tanks):
            for j, projectile in enumerate(projectiles):
                if self.detect(tank, projectile):
                    collisions.append((i, j))
        return collisions