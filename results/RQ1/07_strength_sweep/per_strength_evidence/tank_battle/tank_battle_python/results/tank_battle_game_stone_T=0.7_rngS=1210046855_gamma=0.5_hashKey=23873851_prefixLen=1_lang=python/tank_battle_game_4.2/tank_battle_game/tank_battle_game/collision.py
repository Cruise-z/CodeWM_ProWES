"""Collision detection module for the tank battle game."""

from typing import Tuple
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game entities."""
    
    def __init__(self) -> None:
        """Initialize the collision detector."""
        pass
    
    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """Detect if a collision occurs between the tank and projectile.
        
        Args:
            tank: The tank entity to check collision with.
            projectile: The projectile entity to check collision with.
            
        Returns:
            bool: True if a collision is detected, False otherwise.
        """
        # Simple distance-based collision detection
        # In a real implementation, this would use more sophisticated methods
        tank_x, tank_y = tank._position
        proj_x, proj_y = projectile._position
        
        # Calculate distance between tank and projectile
        distance_squared = (tank_x - proj_x) ** 2 + (tank_y - proj_y) ** 2
        
        # Assume collision radius of 1.0 for simplicity
        # In a real game, this would be configurable
        collision_radius_squared = 1.0 ** 2
        
        return distance_squared <= collision_radius_squared