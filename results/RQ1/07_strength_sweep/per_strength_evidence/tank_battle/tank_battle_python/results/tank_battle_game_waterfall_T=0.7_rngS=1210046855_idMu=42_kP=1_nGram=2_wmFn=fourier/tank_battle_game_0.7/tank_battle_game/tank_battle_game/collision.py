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
        
        Creates an empty list to store collision pairs.
        """
        self._collisions: List[Tuple[Tank, Projectile]] = []

    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """
        Detect collision between tank and projectile.
        
        Args:
            tank: The tank object to check for collision.
            projectile: The projectile object to check for collision.
            
        Returns:
            True if collision is detected, False otherwise.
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
            # Store the collision pair
            self._collisions.append((tank, projectile))
            return True
            
        return False

    def clear_collisions(self) -> None:
        """
        Clear all recorded collisions.
        
        This method should be called after processing collisions to reset
        the collision list for the next frame.
        """
        self._collisions.clear()

    @property
    def collisions(self) -> List[Tuple[Tank, Projectile]]:
        """
        Get the list of detected collisions.
        
        Returns:
            A list of tuples containing collided tank-projectile pairs.
        """
        return self._collisions