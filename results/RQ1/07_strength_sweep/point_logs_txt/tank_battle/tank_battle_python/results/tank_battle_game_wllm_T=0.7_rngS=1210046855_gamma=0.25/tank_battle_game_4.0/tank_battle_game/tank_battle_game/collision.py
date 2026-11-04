"""
Collision detection module for the tank battle game.

This module implements the collision detection rules for the game.
"""

from typing import Tuple, List
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game entities."""
    
    def __init__(self) -> None:
        """Initialize the collision detector."""
        pass
    
    def detect(self, tank: Tank, projectiles: List[Projectile]) -> List[Tuple[Tank, Projectile]]:
        """Detect collisions between the tank and projectiles.
        
        Args:
            tank: The tank to check for collisions.
            projectiles: A list of projectiles to check for collisions with the tank.
            
        Returns:
            A list of tuples containing collided tank-projectile pairs.
        """
        collided_pairs = []
        
        # In a real implementation, this would contain actual collision detection logic
        # For now, we'll simulate a basic collision check
        for projectile in projectiles:
            # Simple distance-based collision detection
            tank_x, tank_y = tank._position
            proj_x, proj_y = projectile._position
            
            # Calculate distance between tank and projectile
            distance_squared = (tank_x - proj_x) ** 2 + (tank_y - proj_y) ** 2
            
            # Assume collision radius of 10 units for simplicity
            collision_radius_squared = 100.0
            
            if distance_squared <= collision_radius_squared:
                collided_pairs.append((tank, projectile))
        
        return collided_pairs