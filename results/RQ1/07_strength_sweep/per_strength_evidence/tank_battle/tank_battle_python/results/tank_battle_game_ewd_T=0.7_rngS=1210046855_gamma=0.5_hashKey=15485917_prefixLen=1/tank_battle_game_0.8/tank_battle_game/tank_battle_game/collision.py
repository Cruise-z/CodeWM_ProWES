"""
Collision detection module for the tank battle game.

This module implements the collision detection logic between game entities.
"""

from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """
    Collision detection class for the tank battle game.
    
    This class provides methods to detect collisions between different game entities.
    """

    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """
        Detect collision between a tank and a projectile.
        
        Args:
            tank: The tank object to check collision with
            projectile: The projectile object to check collision with
            
        Returns:
            True if collision is detected, False otherwise
        """
        # Check if projectile is active before checking collision
        if not projectile.is_active():
            return False
            
        # Get positions of tank and projectile
        tank_x, tank_y = tank.get_position()
        proj_x, proj_y = projectile.get_position()
        
        # Calculate squared distance to avoid expensive square root operation
        distance_squared = (tank_x - proj_x) ** 2 + (tank_y - proj_y) ** 2
        
        # Return True if distance is less than collision threshold
        # Using squared distance to avoid sqrt calculation
        return distance_squared < 1.0  # Threshold for collision detection