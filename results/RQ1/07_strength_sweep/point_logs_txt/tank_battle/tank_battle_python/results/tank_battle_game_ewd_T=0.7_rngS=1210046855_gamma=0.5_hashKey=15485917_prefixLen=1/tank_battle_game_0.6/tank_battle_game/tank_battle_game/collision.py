"""
Collision detection module for the tank battle game.

This module implements the collision detection logic for the tank battle game,
handling interactions between tanks, projectiles, and other game objects.
"""

from typing import Tuple, List


class Collision:
    """
    Handles collision detection in the tank battle game.
    
    This class provides methods to detect collisions between different game entities
    such as tanks and projectiles.
    """

    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up default parameters for collision detection.
        """
        # Default collision radius for entities
        self._collision_radius = 1.0

    def detect(self, tank_position: Tuple[float, float], 
               projectile_positions: List[Tuple[float, float]]) -> List[bool]:
        """
        Detect collisions between tank and multiple projectiles.
        
        Args:
            tank_position: The (x, y) position of the tank.
            projectile_positions: A list of (x, y) positions of projectiles.
            
        Returns:
            A list of boolean values indicating whether each projectile has collided
            with the tank.
        """
        collisions = []
        
        for proj_pos in projectile_positions:
            # Calculate distance between tank and projectile
            dx = tank_position[0] - proj_pos[0]
            dy = tank_position[1] - proj_pos[1]
            distance_squared = dx * dx + dy * dy
            
            # Compare with collision radius squared to avoid sqrt calculation
            collision_threshold_squared = self._collision_radius * self._collision_radius
            
            # Check if collision occurred
            collisions.append(distance_squared <= collision_threshold_squared)
            
        return collisions