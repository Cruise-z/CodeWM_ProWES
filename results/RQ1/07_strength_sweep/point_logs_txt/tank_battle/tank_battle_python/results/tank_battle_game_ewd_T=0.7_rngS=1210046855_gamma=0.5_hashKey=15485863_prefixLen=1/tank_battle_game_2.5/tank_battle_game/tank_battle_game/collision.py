"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles collision
detection logic between game objects.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """
    Collision detection system for the tank battle game.
    
    This class provides methods to detect collisions between game objects
    such as tanks and projectiles.
    """
    
    def __init__(self) -> None:
        """
        Initialize the collision detection system.
        
        Sets up default parameters for collision detection.
        """
        pass
        
    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """
        Detect collision between a tank and a projectile.
        
        Args:
            tank: The tank object to check collision with
            projectile: The projectile object to check collision with
            
        Returns:
            bool: True if collision is detected, False otherwise
        """
        # Simple collision detection logic:
        # Check if projectile is active and close enough to tank
        # For simplicity, we'll consider a collision if projectile
        # is within a certain distance threshold from tank
        
        # Calculate distance between tank and projectile
        dx = tank.x - projectile.x
        dy = tank.y - projectile.y
        distance_squared = dx * dx + dy * dy
        
        # Define collision threshold (simplified distance check)
        # In a real implementation, this would be more sophisticated
        collision_threshold_squared = 100.0  # 10 units squared
        
        # Return True if collision detected
        return distance_squared <= collision_threshold_squared and projectile.is_active()
        
    def detect_projectile_wall(self, projectile: Projectile, wall_x: float, wall_y: float, 
                              wall_width: float, wall_height: float) -> bool:
        """
        Detect collision between a projectile and a wall.
        
        Args:
            projectile: The projectile to check collision with
            wall_x: X coordinate of the wall's top-left corner
            wall_y: Y coordinate of the wall's top-left corner
            wall_width: Width of the wall
            wall_height: Height of the wall
            
        Returns:
            bool: True if collision is detected, False otherwise
        """
        # Simple rectangular collision detection
        return (projectile.x >= wall_x and 
                projectile.x <= wall_x + wall_width and
                projectile.y >= wall_y and 
                projectile.y <= wall_y + wall_height)
        
    def detect_tank_wall(self, tank: Tank, wall_x: float, wall_y: float, 
                        wall_width: float, wall_height: float) -> bool:
        """
        Detect collision between a tank and a wall.
        
        Args:
            tank: The tank to check collision with
            wall_x: X coordinate of the wall's top-left corner
            wall_y: Y coordinate of the wall's top-left corner
            wall_width: Width of the wall
            wall_height: Height of the wall
            
        Returns:
            bool: True if collision is detected, False otherwise
        """
        # Simple rectangular collision detection
        return (tank.x >= wall_x and 
                tank.x <= wall_x + wall_width and
                tank.y >= wall_y and 
                tank.y <= wall_y + wall_height)