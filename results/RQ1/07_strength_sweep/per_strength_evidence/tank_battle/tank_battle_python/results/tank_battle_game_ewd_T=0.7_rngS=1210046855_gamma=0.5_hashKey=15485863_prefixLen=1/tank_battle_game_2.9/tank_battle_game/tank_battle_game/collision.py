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
    Collision detection system for the tank battle game.
    
    This class provides methods to detect collisions between game objects
    such as tanks and projectiles.
    """
    
    def __init__(self, detection_radius: float = 1.0) -> None:
        """
        Initialize the collision detector with a detection radius.
        
        Args:
            detection_radius: Radius within which collisions are detected (default: 1.0)
        """
        self._detection_radius: float = detection_radius
        
    def detect(self, tank: Tank, projectile: Projectile) -> bool:
        """
        Detect collision between a tank and a projectile.
        
        Args:
            tank: The tank object to check collision with
            projectile: The projectile object to check collision with
            
        Returns:
            bool: True if collision is detected, False otherwise
        """
        # Calculate the distance between tank and projectile
        distance = projectile.get_distance_to(tank.x, tank.y)
        
        # Return True if distance is within detection radius
        return distance <= self._detection_radius
        
    def set_detection_radius(self, radius: float) -> None:
        """
        Set the detection radius for collision detection.
        
        Args:
            radius: New detection radius
        """
        self._detection_radius = radius
        
    def get_detection_radius(self) -> float:
        """
        Get the current detection radius.
        
        Returns:
            float: Current detection radius
        """
        return self._detection_radius