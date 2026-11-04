"""
Collision detection module for the tank battle game.

This module implements the logic for detecting collisions between game entities.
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
        """Detect if any projectile has collided with the tank.
        
        Args:
            tank: The tank entity to check for collisions.
            projectiles: A list of projectile entities to check for collisions.
            
        Returns:
            bool: True if a collision is detected, False otherwise.
        """
        # Get tank position for collision check
        tank_x, tank_y = tank._position
        
        # Check each projectile for collision with tank
        for projectile in projectiles:
            proj_x, proj_y = projectile._position
            
            # Simple distance-based collision detection
            # In a real game, this could be more sophisticated (bounding box, etc.)
            distance_squared = (tank_x - proj_x) ** 2 + (tank_y - proj_y) ** 2
            
            # Assume collision if distance is less than a threshold (e.g., 1.0 unit)
            # This threshold can be adjusted based on game design
            if distance_squared < 1.0:
                return True
                
        return False