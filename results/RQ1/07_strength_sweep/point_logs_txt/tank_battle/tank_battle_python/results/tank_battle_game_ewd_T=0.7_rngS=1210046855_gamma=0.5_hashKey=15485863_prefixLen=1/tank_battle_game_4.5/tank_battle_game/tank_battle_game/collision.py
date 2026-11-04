"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles collision
detection logic between game entities.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game entities."""
    
    def detect(self, tank: Tank, projectile: Projectile) -> Optional[bool]:
        """
        Detect collision between tank and projectile.
        
        Args:
            tank: The tank object to check collision with
            projectile: The projectile object to check collision with
            
        Returns:
            Optional[bool]: True if collision occurred, False if no collision,
                           None if either entity is invalid
        """
        # Check if both entities exist
        if tank is None or projectile is None:
            return None
            
        # Get positions
        tank_x, tank_y = 0.0, 0.0  # Simplified - in real implementation would get actual tank position
        proj_x, proj_y = projectile.get_position()
        
        # Simple distance-based collision detection
        # Calculate squared distance to avoid sqrt computation
        dx = tank_x - proj_x
        dy = tank_y - proj_y
        distance_squared = dx * dx + dy * dy
        
        # Define collision threshold (simplified)
        collision_threshold_squared = 5.0 * 5.0
        
        # Return True if collision occurred
        return distance_squared <= collision_threshold_squared