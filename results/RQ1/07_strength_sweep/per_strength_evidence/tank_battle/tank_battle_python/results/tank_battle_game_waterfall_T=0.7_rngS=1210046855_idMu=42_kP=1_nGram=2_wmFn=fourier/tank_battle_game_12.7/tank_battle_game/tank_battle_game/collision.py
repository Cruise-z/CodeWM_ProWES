"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles collision
detection logic between game objects.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """
    Handles collision detection between game objects.
    
    This class provides methods to detect collisions between tanks and projectiles,
    and other game elements as needed.
    """
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up any necessary internal state for collision detection.
        """
        pass
    
    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """
        Detect if a projectile has collided with a tank.
        
        Args:
            tank: The tank to check for collision
            projectile: The projectile to check for collision
            
        Returns:
            True if the projectile collides with the tank, False otherwise
        """
        # Check if projectile is active and within range
        if not projectile.active:
            return False
            
        # Use the projectile's hit_target method to check collision
        return projectile.hit_target(tank)