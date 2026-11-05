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
        # Simple collision detection based on position proximity
        # In a real implementation, this would use more sophisticated collision detection
        proj_x, proj_y = projectile.get_position()
        tank_x, tank_y = tank.get_position()
        
        # Define collision radius
        collision_radius = 1.0
        
        # Calculate distance between projectile and tank
        dx = proj_x - tank_x
        dy = proj_y - tank_y
        distance_squared = dx * dx + dy * dy
        
        # Check if distance is less than collision radius
        return distance_squared <= collision_radius * collision_radius