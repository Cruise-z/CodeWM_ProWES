"""
Collision detection module for the tank battle game.

This module implements the collision detection logic for the game,
handling interactions between game entities.
"""

from typing import Tuple, List
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """
    Handles collision detection between game entities.
    
    This class provides methods to detect when game objects intersect
    or come into contact with each other.
    """

    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up default parameters for collision detection.
        """
        # Collision detection parameters
        self._collision_radius = 10.0  # Default collision radius for entities

    def detect(self, tank: Tank, projectiles: List[Projectile]) -> bool:
        """
        Detect collisions between the tank and projectiles.
        
        Args:
            tank: The tank object to check for collisions.
            projectiles: A list of projectile objects to check for collisions.
            
        Returns:
            True if a collision is detected, False otherwise.
        """
        # Get tank position
        tank_x, tank_y = tank.get_position()
        
        # Check each projectile for collision with tank
        for projectile in projectiles:
            proj_x, proj_y = projectile.get_position()
            
            # Calculate distance between tank and projectile
            dx = tank_x - proj_x
            dy = tank_y - proj_y
            distance_squared = dx * dx + dy * dy
            
            # Compare with collision radius squared to avoid sqrt calculation
            if distance_squared <= self._collision_radius * self._collision_radius:
                return True
                
        return False

    def detect_projectile_collision(self, projectile1: Projectile, 
                                   projectile2: Projectile) -> bool:
        """
        Detect collision between two projectiles.
        
        Args:
            projectile1: First projectile to check.
            projectile2: Second projectile to check.
            
        Returns:
            True if the projectiles collide, False otherwise.
        """
        # Get positions of both projectiles
        pos1_x, pos1_y = projectile1.get_position()
        pos2_x, pos2_y = projectile2.get_position()
        
        # Calculate distance between projectiles
        dx = pos1_x - pos2_x
        dy = pos1_y - pos2_y
        distance_squared = dx * dx + dy * dy
        
        # Compare with collision radius squared
        if distance_squared <= self._collision_radius * self._collision_radius:
            return True
            
        return False

    def set_collision_radius(self, radius: float) -> None:
        """
        Set the collision detection radius.
        
        Args:
            radius: The new collision radius to use for detection.
        """
        self._collision_radius = radius

    def get_collision_radius(self) -> float:
        """
        Get the current collision detection radius.
        
        Returns:
            The current collision radius.
        """
        return self._collision_radius