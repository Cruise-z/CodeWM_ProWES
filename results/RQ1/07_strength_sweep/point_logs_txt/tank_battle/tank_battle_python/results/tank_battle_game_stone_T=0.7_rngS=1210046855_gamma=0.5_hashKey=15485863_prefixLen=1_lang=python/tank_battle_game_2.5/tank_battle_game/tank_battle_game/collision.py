"""
Collision detection module for the tank battle game.

This module implements the Collision class with methods to detect
collisions between game objects.
"""

from typing import Tuple
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game objects."""
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up any necessary parameters for collision detection.
        """
        # Currently no special initialization needed
        pass
        
    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """
        Detect if a projectile has collided with a tank.
        
        This method determines if the projectile's current position
        is within the bounds of the tank.
        
        Args:
            tank: The tank object to check collision against
            projectile: The projectile object to check collision with
            
        Returns:
            bool: True if there is a collision, False otherwise
        """
        # Simple collision detection: check if projectile is near tank
        # In a real implementation, this would be more sophisticated
        # Using distance-based detection or bounding box intersection
        
        # Calculate distance between tank and projectile
        dx = projectile.x - tank.x
        dy = projectile.y - tank.y
        distance_squared = dx * dx + dy * dy
        
        # Define collision threshold (simplified circle collision)
        collision_threshold_squared = 5.0 * 5.0
        
        return distance_squared <= collision_threshold_squared