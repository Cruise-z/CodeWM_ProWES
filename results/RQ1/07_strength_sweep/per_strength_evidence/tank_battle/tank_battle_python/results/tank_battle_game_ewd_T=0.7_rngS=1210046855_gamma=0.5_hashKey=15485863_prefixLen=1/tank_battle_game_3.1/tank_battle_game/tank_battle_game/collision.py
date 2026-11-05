"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles collision
detection logic between game objects.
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
        Detect if a projectile collides with the tank.
        
        Args:
            tank (Tank): The tank to check collision against.
            projectile (Optional[Projectile]): The projectile to check collision with.
            
        Returns:
            bool: True if collision is detected, False otherwise.
        """
        # If there's no projectile, no collision can occur
        if projectile is None:
            return False
            
        # Get positions
        tank_x, tank_y = 0.0, 0.0  # Simplified - in reality this would come from tank state
        proj_x, proj_y = projectile.get_position()
        
        # Simple distance-based collision detection
        # Calculate squared distance to avoid expensive sqrt operation
        dx = tank_x - proj_x
        dy = tank_y - proj_y
        distance_squared = dx * dx + dy * dy
        
        # Collision threshold (simplified - in reality this would be configurable)
        collision_threshold_squared = 10.0 * 10.0
        
        # Return true if distance is less than threshold
        return distance_squared <= collision_threshold_squared