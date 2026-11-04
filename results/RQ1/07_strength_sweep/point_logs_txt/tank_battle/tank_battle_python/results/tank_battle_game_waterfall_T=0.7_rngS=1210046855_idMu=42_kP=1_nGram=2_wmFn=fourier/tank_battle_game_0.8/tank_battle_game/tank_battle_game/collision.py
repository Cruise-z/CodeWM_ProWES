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
        
        Sets up internal state for tracking collisions.
        """
        self._collisions: List[Tuple[object, object]] = []

    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """
        Detect collision between tank and projectile.
        
        Args:
            tank: The tank object to check for collision.
            projectile: The projectile object to check for collision.
            
        Returns:
            True if a collision is detected, False otherwise.
        """
        # Simple distance-based collision detection
        tank_pos = tank.position
        proj_pos = projectile.position
        
        # Calculate squared distance to avoid expensive sqrt operation
        dx = tank_pos[0] - proj_pos[0]
        dy = tank_pos[1] - proj_pos[1]
        distance_squared = dx * dx + dy * dy
        
        # Assume collision radius of 1.0 for simplicity
        collision_radius_squared = 1.0 * 1.0
        
        # Check if distance is less than or equal to collision radius
        if distance_squared <= collision_radius_squared:
            self._collisions.append((tank, projectile))
            return True
            
        return False

    def get_collisions(self) -> List[Tuple[object, object]]:
        """
        Get the list of detected collisions.
        
        Returns:
            A list of tuples representing detected collisions between objects.
        """
        return self._collisions.copy()

    def clear_collisions(self) -> None:
        """
        Clear the list of detected collisions.
        
        This should be called after processing collisions to reset the state.
        """
        self._collisions.clear()