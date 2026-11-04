"""
Collision detection module for the tank battle game.

This module implements the collision detection logic for the game,
handling interactions between tanks, projectiles, and other game elements.
"""

from typing import Tuple, Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game entities."""
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up any necessary data structures for collision detection.
        """
        pass
    
    def detect(self, tank: Tank, projectile: Projectile, 
               threshold: float = 1.0) -> Optional[Tuple[bool, str]]:
        """
        Detect collisions between tank and projectile.
        
        Args:
            tank: The tank object to check for collisions
            projectile: The projectile object to check for collisions
            threshold: Distance threshold for collision detection
            
        Returns:
            Optional[Tuple[bool, str]]: A tuple containing:
                - bool: True if collision detected, False otherwise
                - str: Description of the collision type or None if no collision
        """
        # Get positions of tank and projectile
        tank_pos = tank.position
        proj_pos = projectile.position
        
        # Calculate distance between tank and projectile
        dx = tank_pos[0] - proj_pos[0]
        dy = tank_pos[1] - proj_pos[1]
        distance_squared = dx * dx + dy * dy
        
        # Check if distance is less than threshold
        if distance_squared < threshold * threshold:
            # Collision detected
            return (True, "tank_projectile_collision")
        
        # No collision detected
        return (False, None)