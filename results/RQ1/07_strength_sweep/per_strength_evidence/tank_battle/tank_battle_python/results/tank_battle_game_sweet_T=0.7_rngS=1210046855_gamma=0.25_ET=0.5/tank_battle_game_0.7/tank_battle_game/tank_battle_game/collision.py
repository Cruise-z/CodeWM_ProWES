"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles collision detection logic
between game entities.
"""

from typing import Tuple, List, Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """
    Collision detection system for the tank battle game.
    
    This class encapsulates all collision detection logic between game entities.
    """
    
    def __init__(self) -> None:
        """
        Initialize the collision detection system.
        
        Sets up any necessary internal state for collision detection.
        """
        pass
    
    def detect(self, tank: Tank, projectile: Projectile) -> Optional[bool]:
        """
        Detect collision between tank and projectile.
        
        Args:
            tank (Tank): The tank object to check collision with.
            projectile (Projectile): The projectile object to check collision with.
            
        Returns:
            Optional[bool]: True if collision is detected, False if no collision,
                           None if detection cannot be performed.
        """
        # Simple distance-based collision detection
        # Calculate distance between tank and projectile
        dx = tank.x - projectile.x
        dy = tank.y - projectile.y
        distance_squared = dx * dx + dy * dy
        
        # Assume collision radius of 10 units for simplicity
        collision_radius_squared = 100.0  # 10^2
        
        # Return True if distance is less than or equal to collision radius
        if distance_squared <= collision_radius_squared:
            return True
        else:
            return False
    
    def detect_projectile_boundary(self, projectile: Projectile, 
                                  boundary_x: float, boundary_y: float) -> Optional[bool]:
        """
        Detect if projectile has hit game boundary.
        
        Args:
            projectile (Projectile): The projectile to check.
            boundary_x (float): X coordinate of game boundary.
            boundary_y (float): Y coordinate of game boundary.
            
        Returns:
            Optional[bool]: True if projectile hit boundary, False otherwise,
                           None if detection cannot be performed.
        """
        # Check if projectile is outside game boundaries
        if (projectile.x < 0 or projectile.x > boundary_x or 
            projectile.y < 0 or projectile.y > boundary_y):
            return True
        else:
            return False