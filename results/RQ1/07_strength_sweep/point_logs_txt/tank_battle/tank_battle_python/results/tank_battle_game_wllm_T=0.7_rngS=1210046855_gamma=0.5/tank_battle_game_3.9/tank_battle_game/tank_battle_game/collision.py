"""
Collision detection module for the tank battle game.

This module implements collision detection logic between game entities.
"""

from typing import Tuple, Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game entities."""
    
    def __init__(self) -> None:
        """Initialize the collision detector."""
        pass
    
    def detect_tank_projectile_collision(self, tank: Tank, projectile: Projectile) -> bool:
        """Detect if a tank and projectile are colliding.
        
        Args:
            tank (Tank): The tank to check collision with.
            projectile (Projectile): The projectile to check collision with.
            
        Returns:
            bool: True if collision is detected, False otherwise.
        """
        if not projectile.get_active():
            return False
            
        # Get positions
        tank_pos = tank.get_position()
        proj_pos = projectile.get_position()
        
        # Calculate squared distance to avoid sqrt computation
        dx = proj_pos[0] - tank_pos[0]
        dy = proj_pos[1] - tank_pos[1]
        distance_squared = dx * dx + dy * dy
        
        # Collision threshold (arbitrary value, could be configurable)
        collision_threshold_squared = 100.0
        
        return distance_squared < collision_threshold_squared
    
    def detect_projectile_boundary_collision(self, projectile: Projectile, 
                                          boundary_x: float, boundary_y: float) -> bool:
        """Detect if a projectile has hit the game boundary.
        
        Args:
            projectile (Projectile): The projectile to check.
            boundary_x (float): X boundary coordinate.
            boundary_y (float): Y boundary coordinate.
            
        Returns:
            bool: True if projectile hit boundary, False otherwise.
        """
        pos = projectile.get_position()
        return (pos[0] <= 0 or pos[0] >= boundary_x or 
                pos[1] <= 0 or pos[1] >= boundary_y)
    
    def detect_tank_boundary_collision(self, tank: Tank, 
                                     boundary_x: float, boundary_y: float) -> bool:
        """Detect if a tank has hit the game boundary.
        
        Args:
            tank (Tank): The tank to check.
            boundary_x (float): X boundary coordinate.
            boundary_y (float): Y boundary coordinate.
            
        Returns:
            bool: True if tank hit boundary, False otherwise.
        """
        pos = tank.get_position()
        return (pos[0] <= 0 or pos[0] >= boundary_x or 
                pos[1] <= 0 or pos[1] >= boundary_y)