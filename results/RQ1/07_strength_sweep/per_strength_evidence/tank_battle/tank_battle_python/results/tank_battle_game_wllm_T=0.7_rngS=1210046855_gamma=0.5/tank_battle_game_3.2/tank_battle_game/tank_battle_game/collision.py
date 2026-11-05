"""
Collision detection module for the tank battle game.

This module implements collision detection logic between game objects.
"""

from typing import Tuple, Union
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game objects."""
    
    def __init__(self) -> None:
        """Initialize the collision detector."""
        pass
    
    def detect_tank_projectile(self, tank: Tank, projectile: Projectile) -> bool:
        """Detect collision between a tank and a projectile.
        
        Args:
            tank: The tank object to check collision with
            projectile: The projectile object to check collision with
            
        Returns:
            True if collision occurs, False otherwise
        """
        # Simple distance-based collision detection
        tank_x, tank_y = tank.position
        proj_x, proj_y = projectile.position
        
        # Calculate squared distance to avoid expensive sqrt operation
        dx = tank_x - proj_x
        dy = tank_y - proj_y
        distance_squared = dx * dx + dy * dy
        
        # Assume tank radius is 1.0 and projectile radius is 0.5
        # Collision occurs if distance is less than sum of radii (1.5)
        return distance_squared < 2.25
    
    def detect_projectile_boundary(self, projectile: Projectile, 
                                  boundary_x: float = 100.0, 
                                  boundary_y: float = 100.0) -> bool:
        """Detect if a projectile has hit the game boundary.
        
        Args:
            projectile: The projectile to check
            boundary_x: Width of the game area
            boundary_y: Height of the game area
            
        Returns:
            True if projectile is outside boundaries, False otherwise
        """
        proj_x, proj_y = projectile.position
        
        # Check if projectile is outside the game boundaries
        return (proj_x < 0 or proj_x > boundary_x or 
                proj_y < 0 or proj_y > boundary_y)
    
    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """Detect collisions between tank and projectile.
        
        This method is the main interface for detecting collisions.
        
        Args:
            tank: The tank object to check
            projectile: The projectile object to check
            
        Returns:
            True if collision occurs, False otherwise
        """
        return self.detect_tank_projectile(tank, projectile)