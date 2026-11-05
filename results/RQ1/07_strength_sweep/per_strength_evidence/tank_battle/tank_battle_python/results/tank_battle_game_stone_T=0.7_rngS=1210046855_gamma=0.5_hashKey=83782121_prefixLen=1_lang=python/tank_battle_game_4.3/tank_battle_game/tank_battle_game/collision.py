"""
Collision detection module for the tank battle game.

This module implements the collision detection logic for game objects.
"""

from typing import Tuple, List, Any
from tank_battle_game.projectile import Projectile
from tank_battle_game.tank import Tank


class Collision:
    """Handles collision detection between game objects."""
    
    def __init__(self) -> None:
        """Initialize the collision detector."""
        pass
    
    def detect(self, projectile: Projectile, tank: Tank) -> bool:
        """Detect if a projectile collides with a tank.
        
        Args:
            projectile: The projectile to check for collision.
            tank: The tank to check for collision.
            
        Returns:
            True if there is a collision, False otherwise.
        """
        # Simple distance-based collision detection
        proj_pos = projectile.get_position()
        tank_pos = tank.get_position()
        
        # Calculate distance between projectile and tank
        dx = proj_pos[0] - tank_pos[0]
        dy = proj_pos[1] - tank_pos[1]
        distance_squared = dx * dx + dy * dy
        
        # Assume collision radius for tank and projectile
        collision_radius = 1.0
        
        # Check if distance is less than sum of radii
        return distance_squared <= collision_radius * collision_radius
    
    def detect_multiple(self, projectiles: List[Projectile], tanks: List[Tank]) -> List[Tuple[int, int]]:
        """Detect collisions between multiple projectiles and tanks.
        
        Args:
            projectiles: List of projectiles to check.
            tanks: List of tanks to check.
            
        Returns:
            List of tuples (projectile_index, tank_index) representing detected collisions.
        """
        collisions = []
        
        for i, projectile in enumerate(projectiles):
            if not projectile.is_active():
                continue
                
            for j, tank in enumerate(tanks):
                if self.detect(projectile, tank):
                    collisions.append((i, j))
                    
        return collisions
    
    def detect_projectile_bounds(self, projectile: Projectile, bounds: Tuple[float, float, float, float]) -> bool:
        """Detect if a projectile has hit the game boundaries.
        
        Args:
            projectile: The projectile to check.
            bounds: Tuple of (min_x, max_x, min_y, max_y) representing game boundaries.
            
        Returns:
            True if the projectile is outside the bounds, False otherwise.
        """
        pos = projectile.get_position()
        min_x, max_x, min_y, max_y = bounds
        
        return (pos[0] < min_x or pos[0] > max_x or 
                pos[1] < min_y or pos[1] > max_y)