"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles collision detection
between game entities like tanks and projectiles.
"""

from typing import Tuple, List
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game entities."""
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up default parameters for collision detection.
        """
        self._collision_distance = 10.0  # Default distance for collision detection
    
    def detect(self, tank: Tank, projectiles: List[Projectile]) -> List[Tuple[int, int]]:
        """
        Detect collisions between the tank and projectiles.
        
        Args:
            tank: The tank object to check for collisions
            projectiles: A list of projectile objects to check for collisions
            
        Returns:
            A list of tuples representing collided projectile indices and tank index.
            Each tuple contains (projectile_index, tank_index).
        """
        collisions = []
        
        # Get tank position for collision check
        tank_position = tank._position
        
        # Check each projectile for collision with the tank
        for i, projectile in enumerate(projectiles):
            projectile_position = projectile._position
            
            # Calculate distance between tank and projectile
            dx = tank_position[0] - projectile_position[0]
            dy = tank_position[1] - projectile_position[1]
            distance_squared = dx * dx + dy * dy
            
            # Compare with squared collision distance to avoid sqrt calculation
            if distance_squared <= self._collision_distance * self._collision_distance:
                collisions.append((i, 0))  # 0 represents the tank index
                
        return collisions