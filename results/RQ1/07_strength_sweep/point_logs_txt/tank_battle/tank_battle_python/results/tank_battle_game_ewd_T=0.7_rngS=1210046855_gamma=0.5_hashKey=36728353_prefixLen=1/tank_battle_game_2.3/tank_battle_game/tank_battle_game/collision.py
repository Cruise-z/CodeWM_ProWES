"""
Collision detection module for the tank battle game.

This module implements collision checking logic between game entities.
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
        """Detect collisions between tank and projectiles.
        
        Args:
            tank: The tank object to check for collisions.
            projectiles: List of projectile objects to check for collisions.
            
        Returns:
            bool: True if a collision is detected, False otherwise.
        """
        # Simple distance-based collision detection
        # In a real implementation, this would use more sophisticated algorithms
        tank_position = tank._position
        
        for projectile in projectiles:
            projectile_position = projectile._position
            
            # Calculate distance between tank and projectile
            distance = ((tank_position[0] - projectile_position[0]) ** 2 +
                       (tank_position[1] - projectile_position[1]) ** 2) ** 0.5
            
            # If distance is less than a threshold, consider it a collision
            # Threshold value can be adjusted based on game design
            if distance < 10.0:  # Arbitrary collision threshold
                return True
                
        return False