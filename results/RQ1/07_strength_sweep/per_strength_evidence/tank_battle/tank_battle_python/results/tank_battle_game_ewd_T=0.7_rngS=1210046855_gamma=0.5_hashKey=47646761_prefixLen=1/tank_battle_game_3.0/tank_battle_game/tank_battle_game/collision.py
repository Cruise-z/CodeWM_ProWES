"""
Collision detection module for the tank battle game.

This module implements the collision checking logic between game objects.
"""

from typing import Optional
from tank_battle_game.projectile import Projectile
from tank_battle_game.tank import Tank


class Collision:
    """
    Collision detection class for handling game object interactions.
    
    This class provides methods to detect collisions between projectiles
    and tanks, implementing the core collision rules of the game.
    """

    def __init__(self) -> None:
        """Initialize the collision detector with default parameters."""
        self._collision_distance: float = 1.0  # Distance threshold for collision

    def detect(self, projectile: Projectile, tank: Tank) -> bool:
        """
        Detect if a projectile has collided with a tank.
        
        Args:
            projectile: The projectile to check for collision
            tank: The tank to check for collision
            
        Returns:
            True if collision detected, False otherwise
        """
        # Get positions of both objects
        proj_x, proj_y = projectile.get_position()
        tank_x, tank_y = tank.get_position()
        
        # Calculate distance between projectile and tank
        dx = proj_x - tank_x
        dy = proj_y - tank_y
        distance_squared = dx * dx + dy * dy
        
        # Compare with collision distance squared (avoiding sqrt calculation)
        return distance_squared <= self._collision_distance * self._collision_distance

    def set_collision_distance(self, distance: float) -> None:
        """
        Set the collision distance threshold.
        
        Args:
            distance: New collision distance threshold
        """
        self._collision_distance = distance

    def get_collision_distance(self) -> float:
        """
        Get the current collision distance threshold.
        
        Returns:
            Current collision distance threshold
        """
        return self._collision_distance