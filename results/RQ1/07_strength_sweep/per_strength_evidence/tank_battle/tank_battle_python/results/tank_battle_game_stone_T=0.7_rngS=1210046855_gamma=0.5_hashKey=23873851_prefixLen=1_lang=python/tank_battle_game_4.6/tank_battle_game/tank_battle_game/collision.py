"""Collision detection module for the tank battle game."""

from typing import Tuple, List
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game entities."""
    
    def __init__(self) -> None:
        """Initialize the collision detector."""
        pass
    
    def detect(
        self, 
        tank: Tank, 
        projectile: Projectile, 
        tolerance: float = 1.0
    ) -> bool:
        """Detect if a projectile has collided with a tank.
        
        Args:
            tank: The tank to check for collision.
            projectile: The projectile to check for collision.
            tolerance: Distance threshold for considering a collision.
            
        Returns:
            bool: True if collision detected, False otherwise.
        """
        # Calculate distance between tank and projectile positions
        tank_x, tank_y = tank._position
        proj_x, proj_y = projectile._position
        
        # Simple Euclidean distance calculation
        distance_squared = (tank_x - proj_x) ** 2 + (tank_y - proj_y) ** 2
        distance = distance_squared ** 0.5
        
        # Check if distance is less than tolerance
        return distance < tolerance