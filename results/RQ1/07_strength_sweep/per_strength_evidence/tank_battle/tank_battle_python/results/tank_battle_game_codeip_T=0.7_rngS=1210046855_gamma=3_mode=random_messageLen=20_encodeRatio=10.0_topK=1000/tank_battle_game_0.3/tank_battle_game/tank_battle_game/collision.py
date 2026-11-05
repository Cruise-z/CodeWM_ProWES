"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles collision detection
between game entities.
"""

from typing import Tuple, List
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game entities."""
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Creates a collision detector with default settings.
        """
        pass
    
    def detect(self, tank: Tank, projectiles: List[Projectile]) -> bool:
        """
        Detect collisions between the tank and projectiles.
        
        Args:
            tank: The tank object to check for collisions
            projectiles: A list of projectile objects to check for collisions
            
        Returns:
            True if a collision is detected, False otherwise
        """
        # Simple distance-based collision detection
        tank_x, tank_y = tank.position
        
        for projectile in projectiles:
            proj_x, proj_y = projectile.position
            # Calculate distance between tank and projectile
            distance_squared = (tank_x - proj_x) ** 2 + (tank_y - proj_y) ** 2
            
            # Assume collision radius of 1.0 for simplicity
            # In a real game, this would be configurable
            if distance_squared <= 1.0:
                return True
                
        return False