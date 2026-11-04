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
        """
        Initialize the collision detector.
        
        Sets up internal state for tracking collisions.
        """
        self._collisions = []

    def detect(self, tank: Tank, projectiles: List[Projectile]) -> List[Tuple[Tank, Projectile]]:
        """
        Detect collisions between the tank and projectiles.
        
        Args:
            tank: The tank entity to check for collisions.
            projectiles: List of projectile entities to check for collisions.
            
        Returns:
            List of tuples containing collided tank-projectile pairs.
        """
        collided_pairs = []
        
        # Check each projectile for collision with tank
        for projectile in projectiles:
            if projectile.active:  # Only check active projectiles
                # Simple distance-based collision detection
                tank_x, tank_y = tank.position
                proj_x, proj_y = projectile.position
                
                # Calculate distance between tank and projectile
                dx = tank_x - proj_x
                dy = tank_y - proj_y
                distance_squared = dx * dx + dy * dy
                
                # Assume collision radius of 10 units for simplicity
                collision_radius_squared = 100.0
                
                if distance_squared <= collision_radius_squared:
                    collided_pairs.append((tank, projectile))
                    
        return collided_pairs