"""
Collision detection module for the tank battle game.

This module implements the collision detection logic between game objects.
"""

from typing import Tuple, List
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game objects."""
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up the collision detection system with default parameters.
        """
        pass
    
    def detect(self, tank: Tank, projectiles: List[Projectile]) -> bool:
        """
        Detect collisions between tank and projectiles.
        
        Args:
            tank: The tank object to check for collisions
            projectiles: List of projectile objects to check for collisions
            
        Returns:
            bool: True if collision detected, False otherwise
        """
        # Simple distance-based collision detection
        # In a real implementation, this would use more sophisticated methods
        tank_position = tank._position
        
        for projectile in projectiles:
            proj_position = projectile._position
            
            # Calculate distance between tank and projectile
            dx = tank_position[0] - proj_position[0]
            dy = tank_position[1] - proj_position[1]
            distance_squared = dx * dx + dy * dy
            
            # Assume collision radius of 1.0 for simplicity
            # In a real implementation, this would use actual sizes
            collision_radius_squared = 1.0 * 1.0
            
            if distance_squared <= collision_radius_squared:
                return True
                
        return False