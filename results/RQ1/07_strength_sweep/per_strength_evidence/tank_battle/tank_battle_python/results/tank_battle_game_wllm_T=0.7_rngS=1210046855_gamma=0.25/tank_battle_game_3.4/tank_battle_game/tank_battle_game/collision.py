"""
Collision detection module for the tank battle game.

This module implements the collision detection logic between game entities.
"""

from typing import Tuple, List
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game entities."""
    
    def __init__(self) -> None:
        """Initialize the collision detector."""
        pass
    
    def detect(self, tank: Tank, projectiles: List[Projectile]) -> bool:
        """Detect collisions between the tank and projectiles.
        
        Args:
            tank: The tank entity to check for collisions.
            projectiles: A list of projectile entities to check for collisions.
            
        Returns:
            True if a collision is detected, False otherwise.
        """
        # Simple collision detection: check if any projectile is at the same position as the tank
        tank_position = tank.position
        
        for projectile in projectiles:
            if projectile.position == tank_position:
                return True
                
        return False