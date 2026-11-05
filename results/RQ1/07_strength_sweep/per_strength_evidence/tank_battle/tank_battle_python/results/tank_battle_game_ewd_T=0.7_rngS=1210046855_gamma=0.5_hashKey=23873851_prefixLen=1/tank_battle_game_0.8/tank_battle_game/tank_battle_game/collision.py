"""
Collision detection module for the tank battle game.

This module implements the collision detection logic between game objects.
"""

from typing import Tuple, List
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game objects."""
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up any necessary internal state for collision detection.
        """
        pass
    
    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """
        Detect collision between tank and projectile.
        
        Args:
            tank: The tank object to check for collision.
            projectile: The projectile object to check for collision.
            
        Returns:
            bool: True if collision is detected, False otherwise.
        """
        # Simple distance-based collision detection
        # Calculate the distance between tank and projectile positions
        dx = tank.position[0] - projectile.position[0]
        dy = tank.position[1] - projectile.position[1]
        distance_squared = dx * dx + dy * dy
        
        # Define a collision threshold (radius sum)
        # For simplicity, we'll assume both tank and projectile have radius 1
        collision_threshold_squared = 4.0  # (1+1)^2
        
        return distance_squared <= collision_threshold_squared