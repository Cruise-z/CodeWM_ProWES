"""
Collision detection module for the tank battle game.

This module implements collision detection logic between game entities.
"""

from typing import Tuple, List
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """
    Handles collision detection between game entities.
    
    This class provides methods to detect collisions between tanks, projectiles,
    and other game elements.
    """
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up any necessary internal state for collision detection.
        """
        pass
    
    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """
        Detect collision between a tank and a projectile.
        
        Args:
            tank: The tank instance to check collision with.
            projectile: The projectile instance to check collision with.
            
        Returns:
            bool: True if collision is detected, False otherwise.
        """
        # Simple distance-based collision detection
        # In a real implementation, this would use more sophisticated collision detection
        tank_x, tank_y = tank._position
        proj_x, proj_y = projectile._position
        
        # Calculate distance between tank and projectile
        dx = tank_x - proj_x
        dy = tank_y - proj_y
        distance_squared = dx * dx + dy * dy
        
        # Assume tank and projectile have a radius for collision detection
        # Using a simple threshold for demonstration
        collision_radius = 1.0
        collision_threshold = collision_radius * collision_radius
        
        return distance_squared <= collision_threshold
    
    def detect_wall_collision(self, projectile: Projectile, 
                             bounds: Tuple[float, float, float, float]) -> bool:
        """
        Detect if a projectile has collided with game boundaries.
        
        Args:
            projectile: The projectile to check for wall collision.
            bounds: Tuple of (left, right, top, bottom) boundaries.
            
        Returns:
            bool: True if collision with wall is detected, False otherwise.
        """
        proj_x, proj_y = projectile._position
        left, right, top, bottom = bounds
        
        return (proj_x <= left or proj_x >= right or 
                proj_y <= top or proj_y >= bottom)