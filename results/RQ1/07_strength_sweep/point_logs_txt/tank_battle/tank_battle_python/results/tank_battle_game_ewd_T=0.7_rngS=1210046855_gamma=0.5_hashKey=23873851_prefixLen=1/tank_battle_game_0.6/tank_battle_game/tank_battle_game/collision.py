"""
Collision detection module for the tank battle game.

This module implements the collision detection logic for game objects.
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
            tank: The tank object to check collision with.
            projectile: The projectile object to check collision with.
            
        Returns:
            bool: True if collision is detected, False otherwise.
        """
        # Simple distance-based collision detection
        # Calculate the distance between tank and projectile positions
        dx = tank.position[0] - projectile.position[0]
        dy = tank.position[1] - projectile.position[1]
        distance_squared = dx * dx + dy * dy
        
        # Define a collision threshold (radius sum)
        # For simplicity, we'll assume fixed sizes
        tank_radius = 1.0
        projectile_radius = 0.5
        collision_threshold_squared = (tank_radius + projectile_radius) ** 2
        
        # Return whether distance is less than or equal to threshold
        return distance_squared <= collision_threshold_squared