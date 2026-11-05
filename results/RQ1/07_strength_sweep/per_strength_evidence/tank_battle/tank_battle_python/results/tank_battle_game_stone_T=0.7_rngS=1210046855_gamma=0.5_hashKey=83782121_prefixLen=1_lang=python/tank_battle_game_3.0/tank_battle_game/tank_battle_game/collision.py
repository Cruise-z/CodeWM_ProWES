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
    
    def detect(self, tank: Tank, projectiles: List[Projectile]) -> bool:
        """Detect if any projectile collides with the tank.
        
        Args:
            tank: The tank to check for collisions.
            projectiles: A list of projectiles to check against the tank.
            
        Returns:
            True if a collision is detected, False otherwise.
        """
        # In a real implementation, this would check if any projectile's position
        # is within a certain distance of the tank's position
        tank_position = tank.position
        
        for projectile in projectiles:
            projectile_position = projectile.position
            # Simple distance-based collision detection
            distance_squared = ((tank_position[0] - projectile_position[0]) ** 2 +
                               (tank_position[1] - projectile_position[1]) ** 2)
            # Assume collision radius of 1.0 unit
            if distance_squared <= 1.0:
                print("Collision detected between tank and projectile!")
                return True
                
        return False