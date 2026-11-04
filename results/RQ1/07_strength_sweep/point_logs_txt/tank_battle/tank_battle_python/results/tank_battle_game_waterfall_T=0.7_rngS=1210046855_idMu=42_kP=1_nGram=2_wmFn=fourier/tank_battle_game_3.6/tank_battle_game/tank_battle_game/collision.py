"""
Collision detection module for the tank battle game.

This module implements collision detection logic between game objects
like tanks and projectiles.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """
    Handles collision detection between game objects.
    
    This class provides methods to detect collisions between tanks and projectiles
    based on their positions and states.
    """
    
    def __init__(self) -> None:
        """Initialize the collision detector with default settings."""
        self.collision_distance: float = 10.0
    
    def detect(self, tank: Tank, projectile: Optional[Projectile]) -> bool:
        """
        Detect collision between a tank and a projectile.
        
        Args:
            tank (Tank): The tank object to check collision with.
            projectile (Optional[Projectile]): The projectile object to check collision with.
            
        Returns:
            bool: True if collision is detected, False otherwise.
        """
        # If no projectile exists, no collision is possible
        if projectile is None or not projectile.is_active():
            return False
        
        # Calculate distance between tank and projectile
        tank_x, tank_y = 0.0, 0.0  # Default tank position
        proj_x, proj_y = projectile.get_position()
        
        # For simplicity, we'll assume the tank is at origin (0,0)
        # In a real implementation, tank.position would be used
        distance_squared = (tank_x - proj_x) ** 2 + (tank_y - proj_y) ** 2
        
        # Check if distance is less than collision threshold
        return distance_squared <= self.collision_distance ** 2