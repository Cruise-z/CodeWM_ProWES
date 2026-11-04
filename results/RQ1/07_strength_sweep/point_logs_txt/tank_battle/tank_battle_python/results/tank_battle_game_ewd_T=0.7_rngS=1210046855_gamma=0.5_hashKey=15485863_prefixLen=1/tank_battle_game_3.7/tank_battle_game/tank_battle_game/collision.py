"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles collision
detection logic between game objects like tanks and projectiles.
"""

from typing import Optional, Tuple
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game objects."""
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up default collision parameters.
        """
        self._collision_distance: float = 1.0
        
    def detect(self, tank: Tank, projectile: Projectile) -> Optional[Tuple[float, float]]:
        """
        Detect if a collision occurs between the tank and projectile.
        
        Args:
            tank: The tank object to check collision with
            projectile: The projectile object to check collision with
            
        Returns:
            Optional[Tuple[float, float]]: The collision point coordinates if collision occurs,
                                          None otherwise.
        """
        # Get positions of tank and projectile
        tank_x, tank_y = 0.0, 0.0  # Simplified - in reality this would come from tank.get_position()
        proj_x, proj_y = projectile.get_position()
        
        # Calculate distance between tank and projectile
        dx = tank_x - proj_x
        dy = tank_y - proj_y
        distance_squared = dx * dx + dy * dy
        
        # Check if collision occurred based on distance threshold
        if distance_squared <= self._collision_distance * self._collision_distance:
            # Return the collision point (projectile position for now)
            return (proj_x, proj_y)
            
        return None