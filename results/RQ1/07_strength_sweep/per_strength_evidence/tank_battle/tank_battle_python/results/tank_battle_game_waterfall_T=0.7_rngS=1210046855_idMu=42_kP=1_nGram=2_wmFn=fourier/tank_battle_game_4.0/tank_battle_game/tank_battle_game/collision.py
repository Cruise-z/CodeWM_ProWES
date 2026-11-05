"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles collision detection
between game objects like tanks and projectiles.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """
    Handles collision detection between game objects.
    
    This class provides methods to detect collisions between tanks and projectiles
    according to the game's rules.
    """
    
    def __init__(self) -> None:
        """Initialize the collision detector with default settings."""
        pass
    
    def detect(self, tank: Tank, projectile: Optional[Projectile]) -> bool:
        """
        Detect collision between a tank and a projectile.
        
        Args:
            tank (Tank): The tank to check collision against.
            projectile (Optional[Projectile]): The projectile to check collision with.
            
        Returns:
            bool: True if collision occurs between tank and projectile, False otherwise.
        """
        # Check if there is a projectile to check against
        if projectile is None:
            return False
        
        # Check if the projectile collides with the tank
        return projectile.collides_with_tank(tank)