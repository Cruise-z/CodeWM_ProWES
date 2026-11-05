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
               projectile_positions: List[Tuple[float, float]]) -> bool:
        """
        Detect collisions between tank and projectiles.
        
        Args:
            tank_position: The (x, y) position of the tank.
            projectile_positions: A list of (x, y) positions of projectiles.
            
        Returns:
            bool: True if a collision is detected, False otherwise.
        """
        # Check if any projectile is within collision radius of tank
        for proj_pos in projectile_positions:
            distance_squared = ((tank_position[0] - proj_pos[0]) ** 2 + 
                              (tank_position[1] - proj_pos[1]) ** 2)
            if distance_squared <= self._collision_radius ** 2:
                return True
        return False