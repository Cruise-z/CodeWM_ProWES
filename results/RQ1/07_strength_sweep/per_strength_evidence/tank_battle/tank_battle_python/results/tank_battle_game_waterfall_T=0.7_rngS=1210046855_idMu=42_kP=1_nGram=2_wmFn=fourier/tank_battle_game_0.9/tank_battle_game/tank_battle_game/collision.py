"""
Collision detection module for the tank battle game.

This module implements collision detection logic between game entities.
"""

from typing import Tuple
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game entities."""
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up default parameters for collision detection.
        """
        self.tank_radius = 20.0
        self.projectile_radius = 5.0
    
    def detect_tank_projectile_collision(self, tank: Tank, projectile: Projectile) -> bool:
        """
        Detect collision between a tank and a projectile.
        
        Args:
            tank (Tank): The tank to check collision with
            projectile (Projectile): The projectile to check collision with
            
        Returns:
            bool: True if collision detected, False otherwise
        """
        if not projectile.active:
            return False
            
        # Calculate distance between tank and projectile
        import math
        distance = math.sqrt(
            (projectile.x - tank.x) ** 2 + 
            (projectile.y - tank.y) ** 2
        )
        
        # Check if distance is less than sum of radii
        return distance < (self.tank_radius + self.projectile_radius)
    
    def detect_projectile_boundary_collision(self, projectile: Projectile, 
                                          boundary_width: float, 
                                          boundary_height: float) -> bool:
        """
        Detect if projectile has hit game boundaries.
        
        Args:
            projectile (Projectile): The projectile to check
            boundary_width (float): Width of the game boundary
            boundary_height (float): Height of the game boundary
            
        Returns:
            bool: True if projectile hit boundary, False otherwise
        """
        if not projectile.active:
            return False
            
        return (projectile.x < 0 or 
                projectile.x > boundary_width or 
                projectile.y < 0 or 
                projectile.y > boundary_height)
    
    def detect_tank_boundary_collision(self, tank: Tank, 
                                     boundary_width: float, 
                                     boundary_height: float) -> bool:
        """
        Detect if tank has hit game boundaries.
        
        Args:
            tank (Tank): The tank to check
            boundary_width (float): Width of the game boundary
            boundary_height (float): Height of the game boundary
            
        Returns:
            bool: True if tank hit boundary, False otherwise
        """
        return (tank.x < self.tank_radius or 
                tank.x > boundary_width - self.tank_radius or 
                tank.y < self.tank_radius or 
                tank.y > boundary_height - self.tank_radius)