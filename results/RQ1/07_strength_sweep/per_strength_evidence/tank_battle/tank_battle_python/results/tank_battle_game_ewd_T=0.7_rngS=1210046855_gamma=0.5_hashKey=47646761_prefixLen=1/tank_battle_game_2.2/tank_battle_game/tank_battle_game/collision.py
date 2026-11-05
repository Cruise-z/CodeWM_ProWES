"""
Collision detection module for the tank battle game.

This module implements the collision detection logic for game entities.
"""

from typing import Tuple, List, Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """
    Collision detection class for the tank battle game.
    
    This class handles detecting collisions between game entities such as tanks and projectiles.
    """

    def __init__(self) -> None:
        """Initialize the collision detector with default parameters."""
        self._collision_distance = 20.0  # Distance threshold for collision detection
        
    def detect(self, tank: Tank, projectiles: List[Projectile]) -> Optional[Tuple[int, int]]:
        """
        Detect collisions between the tank and active projectiles.
        
        Args:
            tank: The tank object to check for collisions
            projectiles: List of projectile objects to check against
            
        Returns:
            A tuple (tank_index, projectile_index) if a collision is detected,
            or None if no collision occurs
        """
        tank_position = tank.get_position()
        
        for i, projectile in enumerate(projectiles):
            if not projectile.is_active():
                continue
                
            projectile_position = projectile.get_position()
            
            # Calculate distance between tank and projectile
            dx = tank_position[0] - projectile_position[0]
            dy = tank_position[1] - projectile_position[1]
            distance_squared = dx * dx + dy * dy
            
            # Compare with squared collision distance to avoid sqrt calculation
            if distance_squared <= self._collision_distance * self._collision_distance:
                return (0, i)  # Assuming tank index is 0 and projectile index is i
                
        return None
        
    def set_collision_distance(self, distance: float) -> None:
        """
        Set the collision distance threshold.
        
        Args:
            distance: New collision distance threshold
        """
        self._collision_distance = distance
        
    def get_collision_distance(self) -> float:
        """
        Get the current collision distance threshold.
        
        Returns:
            Current collision distance threshold
        """
        return self._collision_distance