"""
Collision detection module for the tank battle game.

This module implements collision detection logic between game entities.
"""

from typing import Tuple, Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game entities."""
    
    def __init__(self, detection_radius: float = 1.0) -> None:
        """Initialize the collision detector.
        
        Args:
            detection_radius: The radius within which collisions are detected.
        """
        self._detection_radius = detection_radius
    
    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """Detect if a collision occurs between a tank and a projectile.
        
        Args:
            tank: The tank entity to check collision with.
            projectile: The projectile entity to check collision with.
            
        Returns:
            True if a collision is detected, False otherwise.
        """
        # Get positions of both entities
        tank_position = tank._position
        projectile_position = projectile._position
        
        # Calculate squared distance to avoid expensive square root operation
        dx = tank_position[0] - projectile_position[0]
        dy = tank_position[1] - projectile_position[1]
        distance_squared = dx * dx + dy * dy
        
        # Compare with squared detection radius
        return distance_squared <= self._detection_radius * self._detection_radius