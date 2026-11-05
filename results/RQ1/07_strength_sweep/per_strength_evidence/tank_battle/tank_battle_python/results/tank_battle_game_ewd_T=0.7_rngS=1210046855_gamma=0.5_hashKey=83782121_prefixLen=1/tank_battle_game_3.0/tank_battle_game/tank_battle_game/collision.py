"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles collision detection
between game entities like tanks and projectiles.
"""

from typing import Tuple, Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game entities."""
    
    def __init__(self) -> None:
        """Initialize the collision detector with default settings."""
        self._collision_distance = 10.0  # Default distance for collision detection
    
    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """Detect if a tank and projectile are colliding.
        
        Args:
            tank: The tank entity to check collision with.
            projectile: The projectile entity to check collision with.
            
        Returns:
            True if the tank and projectile are colliding, False otherwise.
        """
        # Check if the projectile is active before detecting collisions
        if not projectile.is_active():
            return False
        
        # Get positions of both entities
        tank_pos = tank.get_position()
        proj_pos = projectile.get_position()
        
        # Calculate distance between tank and projectile
        distance = self._calculate_distance(tank_pos, proj_pos)
        
        # Check if distance is less than collision threshold
        return distance <= self._collision_distance
    
    def _calculate_distance(self, pos1: Tuple[float, float], pos2: Tuple[float, float]) -> float:
        """Calculate Euclidean distance between two points.
        
        Args:
            pos1: First point as (x, y) coordinates.
            pos2: Second point as (x, y) coordinates.
            
        Returns:
            The Euclidean distance between the two points.
        """
        import math
        dx = pos1[0] - pos2[0]
        dy = pos1[1] - pos2[1]
        return math.sqrt(dx * dx + dy * dy)
    
    def set_collision_distance(self, distance: float) -> None:
        """Set the collision detection distance threshold.
        
        Args:
            distance: The new distance threshold for collision detection.
        """
        self._collision_distance = distance
    
    def get_collision_distance(self) -> float:
        """Get the current collision detection distance threshold.
        
        Returns:
            The current collision distance threshold.
        """
        return self._collision_distance