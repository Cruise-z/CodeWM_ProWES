"""
Collision detection module for the tank battle game.

This module implements the collision detection logic between game entities.
"""

from typing import Tuple, List, Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """
    Collision detection class for the tank battle game.
    
    This class handles detecting collisions between different game entities
    such as tanks and projectiles.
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
            A tuple (tank_index, projectile_index) if a collision is detected,
            or None if no collision occurs
        """
        # Get tank position for collision check
        tank_position = tank._position
        
        # Check each projectile for collision with tank
        for i, projectile in enumerate(projectiles):
            if not projectile.get_active():
                continue
                
            # Get projectile position
            projectile_position = projectile.get_position()
            
            # Simple distance-based collision detection
            # Calculate squared distance to avoid sqrt computation
            dx = tank_position[0] - projectile_position[0]
            dy = tank_position[1] - projectile_position[1]
            distance_squared = dx * dx + dy * dy
            
            # Assume collision radius of 10 units for both tank and projectile
            collision_radius = 10.0
            if distance_squared <= collision_radius * collision_radius:
                return (0, i)  # Return indices (tank index, projectile index)
                
        return None