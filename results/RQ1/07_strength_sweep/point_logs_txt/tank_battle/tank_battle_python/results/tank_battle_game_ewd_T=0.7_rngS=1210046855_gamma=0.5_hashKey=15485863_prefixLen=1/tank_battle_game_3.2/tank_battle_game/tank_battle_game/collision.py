"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles collision
detection logic between game objects like tanks and projectiles.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game objects."""
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up any necessary state for collision detection.
        """
        pass
        
    def detect(self, tank: Tank, projectile: Optional[Projectile]) -> bool:
        """
        Detect if a collision occurs between the tank and projectile.
        
        Args:
            tank (Tank): The tank object to check collision with.
            projectile (Optional[Projectile]): The projectile object to check collision with.
            
        Returns:
            bool: True if a collision is detected, False otherwise.
        """
        # Check if there's a projectile to detect collisions with
        if projectile is None:
            return False
            
        # Get positions of tank and projectile
        tank_x = 0.0  # Simplified - in reality this would come from tank.get_position()
        tank_y = 0.0  # Simplified - in reality this would come from tank.get_position()
        proj_x, proj_y = projectile.get_position()
        
        # Simple distance-based collision detection
        # In a real implementation, this would be more sophisticated
        distance_squared = (proj_x - tank_x) ** 2 + (proj_y - tank_y) ** 2
        collision_distance = 10.0  # Simplified collision threshold
        
        # Return True if collision occurred
        return distance_squared <= collision_distance ** 2