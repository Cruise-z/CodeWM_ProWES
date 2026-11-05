"""
Collision detection module for the tank battle game.

This module implements the logic for detecting collisions between game objects
such as tanks and projectiles.
"""

from typing import Tuple, List
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game objects."""
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up default parameters for collision detection.
        """
        self._collision_threshold = 10.0  # Default distance threshold for collision
    
    def detect(self, tanks: List[Tank], projectiles: List[Projectile]) -> List[Tuple[int, int]]:
        """
        Detect collisions between tanks and projectiles.
        
        Args:
            tanks: List of Tank objects to check for collisions.
            projectiles: List of Projectile objects to check for collisions.
            
        Returns:
            List of tuples containing indices of colliding tank and projectile.
        """
        collisions = []
        
        # Check each tank against each projectile
        for tank_idx, tank in enumerate(tanks):
            for proj_idx, projectile in enumerate(projectiles):
                if self._is_colliding(tank, projectile):
                    collisions.append((tank_idx, proj_idx))
        
        return collisions
    
    def _is_colliding(self, tank: Tank, projectile: Projectile) -> bool:
        """
        Check if a tank and projectile are colliding.
        
        Args:
            tank: Tank object to check.
            projectile: Projectile object to check.
            
        Returns:
            True if the tank and projectile are colliding, False otherwise.
        """
        tank_pos = tank.position
        proj_pos = projectile.position
        
        # Calculate distance between tank and projectile
        dx = tank_pos[0] - proj_pos[0]
        dy = tank_pos[1] - proj_pos[1]
        distance_squared = dx * dx + dy * dy
        
        # Compare with squared threshold to avoid sqrt calculation
        return distance_squared <= self._collision_threshold * self._collision_threshold