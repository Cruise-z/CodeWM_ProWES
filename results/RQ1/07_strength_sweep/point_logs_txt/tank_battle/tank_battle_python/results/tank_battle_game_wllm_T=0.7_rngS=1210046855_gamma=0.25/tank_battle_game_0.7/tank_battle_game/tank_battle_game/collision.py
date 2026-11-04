"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles collision detection logic
between game entities.
"""

from typing import Tuple, List, Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """
    Collision detection system for the tank battle game.
    
    This class encapsulates the logic for detecting collisions between game entities
    such as tanks and projectiles.
    """
    
    def __init__(self) -> None:
        """
        Initialize the collision detection system.
        
        Sets up the collision detection system with default parameters.
        """
        pass
    
    def detect(self, tank: Tank, projectiles: List[Projectile]) -> Optional[List[Tuple[int, int]]]:
        """
        Detect collisions between the tank and a list of projectiles.
        
        Args:
            tank (Tank): The tank to check for collisions.
            projectiles (List[Projectile]): List of projectiles to check for collisions.
            
        Returns:
            Optional[List[Tuple[int, int]]]: List of collision pairs (tank_index, projectile_index)
            if collisions are detected, None otherwise.
        """
        collisions: List[Tuple[int, int]] = []
        
        # Simple distance-based collision detection
        for i, projectile in enumerate(projectiles):
            if projectile.active:  # Only check active projectiles
                # Calculate distance between tank and projectile
                dx = tank.x - projectile.x
                dy = tank.y - projectile.y
                distance_squared = dx * dx + dy * dy
                
                # Assume collision radius of 10 units for simplicity
                collision_radius_squared = 100.0
                
                if distance_squared <= collision_radius_squared:
                    collisions.append((0, i))  # Tank index is 0, projectile index is i
        
        return collisions if collisions else None