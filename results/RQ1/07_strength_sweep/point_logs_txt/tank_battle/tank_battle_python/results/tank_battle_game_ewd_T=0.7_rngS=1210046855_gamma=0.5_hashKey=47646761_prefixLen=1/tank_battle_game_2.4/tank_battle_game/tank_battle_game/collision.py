"""
Collision detection module for the tank battle game.

This module implements the logic for detecting collisions between game entities.
"""

from typing import Tuple, List, Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """
    Collision detection class for the tank battle game.
    
    This class provides methods to detect collisions between different game entities.
    """

    def __init__(self) -> None:
        """Initialize the collision detector."""
        pass

    def detect(self, tank: Tank, projectiles: List[Projectile]) -> Optional[Tuple[int, int]]:
        """
        Detect collisions between the tank and projectiles.
        
        Args:
            tank: The tank object to check for collisions
            projectiles: List of projectile objects to check for collisions
            
        Returns:
            A tuple containing (tank_index, projectile_index) if collision detected,
            None otherwise
        """
        tank_pos = tank.get_position()
        
        for i, projectile in enumerate(projectiles):
            if not projectile.is_active():
                continue
                
            proj_pos = projectile.get_position()
            
            # Simple distance-based collision detection
            distance_squared = ((tank_pos[0] - proj_pos[0]) ** 2 + 
                              (tank_pos[1] - proj_pos[1]) ** 2)
            
            # Assume collision radius of 10 units for both tank and projectile
            if distance_squared <= 100:  # 10^2
                return (0, i)  # Return indices (tank index, projectile index)
                
        return None