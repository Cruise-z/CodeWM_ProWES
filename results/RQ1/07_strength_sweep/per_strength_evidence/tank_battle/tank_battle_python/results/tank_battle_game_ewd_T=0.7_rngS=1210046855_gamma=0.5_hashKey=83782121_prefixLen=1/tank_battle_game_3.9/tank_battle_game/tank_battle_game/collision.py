"""
Collision detection module for the tank battle game.

This module implements collision detection logic between game objects.
"""

from typing import Tuple
from tank_battle_game.projectile import Projectile
from tank_battle_game.tank import Tank


class Collision:
    """Handles collision detection between game objects."""
    
    def __init__(self) -> None:
        """Initialize the collision detector."""
        pass
    
    def detect(self, projectile: Projectile, tank: Tank) -> bool:
        """Detect if a projectile has collided with a tank.
        
        Args:
            projectile: The projectile to check for collision
            tank: The tank to check for collision
            
        Returns:
            True if a collision is detected, False otherwise
        """
        # Get positions of both objects
        proj_x, proj_y = projectile.get_position()
        tank_x, tank_y = tank.get_position()
        
        # Simple distance-based collision detection
        # In a real game, this would be more sophisticated
        distance_squared = (proj_x - tank_x) ** 2 + (proj_y - tank_y) ** 2
        collision_distance = 1.0  # Threshold for collision
        
        # Check if the distance between objects is less than the collision threshold
        return distance_squared <= collision_distance ** 2