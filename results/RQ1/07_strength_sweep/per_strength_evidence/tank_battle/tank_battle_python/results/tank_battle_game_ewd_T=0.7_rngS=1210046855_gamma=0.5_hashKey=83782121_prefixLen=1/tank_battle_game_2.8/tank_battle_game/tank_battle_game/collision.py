"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles collision detection
between game objects like tanks and projectiles.
"""

from typing import Tuple, List
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game objects."""
    
    def __init__(self) -> None:
        """Initialize the collision detector."""
        pass
    
    def detect(self, tank: Tank, projectiles: List[Projectile]) -> List[Projectile]:
        """Detect collisions between the tank and projectiles.
        
        Args:
            tank: The tank to check for collisions.
            projectiles: A list of projectiles to check for collisions with the tank.
            
        Returns:
            A list of projectiles that have collided with the tank.
        """
        collided_projectiles = []
        
        # Get tank position for collision check
        tank_position = tank.position
        
        # Check each projectile for collision with tank
        for projectile in projectiles:
            if not projectile.active:
                continue
                
            # Simple distance-based collision detection
            projectile_position = projectile.position
            distance_squared = ((tank_position[0] - projectile_position[0]) ** 2 +
                               (tank_position[1] - projectile_position[1]) ** 2)
            
            # Assume collision radius of 1.0 unit for simplicity
            collision_radius_squared = 1.0 ** 2
            
            if distance_squared <= collision_radius_squared:
                collided_projectiles.append(projectile)
                
        return collided_projectiles