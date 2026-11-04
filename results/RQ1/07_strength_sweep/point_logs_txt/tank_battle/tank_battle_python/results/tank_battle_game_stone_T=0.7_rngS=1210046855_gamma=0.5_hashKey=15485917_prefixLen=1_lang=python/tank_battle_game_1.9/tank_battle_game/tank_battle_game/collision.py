"""
Collision detection module for the tank battle game.

This module implements the collision detection logic for the game.
"""

from typing import Tuple, List
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """
    Handles collision detection in the tank battle game.
    
    This class provides methods to detect collisions between game objects.
    """
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up any necessary data structures for collision detection.
        """
        pass
    
    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """
        Detect collision between tank and projectile.
        
        Args:
            tank: The tank object to check collision with
            projectile: The projectile object to check collision with
            
        Returns:
            bool: True if collision is detected, False otherwise
        """
        # Simple distance-based collision detection
        # In a real implementation, this would use more sophisticated collision detection
        tank_x, tank_y = tank._position
        proj_x, proj_y = projectile._position
        
        # Calculate distance between tank and projectile
        distance_squared = (tank_x - proj_x) ** 2 + (tank_y - proj_y) ** 2
        
        # Assume collision radius for both tank and projectile
        collision_radius = 10.0
        
        # Check if distance is less than sum of radii
        return distance_squared <= (collision_radius * 2) ** 2