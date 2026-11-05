"""Collision detection module for the tank battle game."""

from typing import Tuple, List
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game objects."""
    
    def __init__(self) -> None:
        """Initialize the collision detector."""
        pass
    
    def detect(self, tank: Tank, projectiles: List[Projectile]) -> bool:
        """Detect collisions between the tank and projectiles.
        
        Args:
            tank: The tank to check for collisions.
            projectiles: List of projectiles to check for collisions with the tank.
            
        Returns:
            bool: True if a collision is detected, False otherwise.
        """
        # Get tank position
        tank_x, tank_y = tank._position
        
        # Check each projectile for collision with tank
        for projectile in projectiles:
            proj_x, proj_y = projectile._position
            
            # Simple distance-based collision detection
            # In a real implementation, this could be more sophisticated
            distance_squared = (tank_x - proj_x) ** 2 + (tank_y - proj_y) ** 2
            
            # Assume collision radius of 1.0 for simplicity
            # This is a basic collision detection approach
            if distance_squared <= 1.0:
                return True
                
        return False